# 部署说明（DEPLOY.md）

> 项目：校园失物招领管理系统 `campus-lost-found`
> 技术栈：JavaEE8（`javax.*`）+ JDK8 + Maven + Tomcat9 + MySQL5.6/8.x + JSTL1.2

## 一、部署方式选择与理由

本次实验在三种可行方式中选择 **本机 Tomcat9 命令行部署 + 同一局域网内外部设备访问**。

| 备选方式 | 是否采用 | 说明 / 判断依据 |
| --- | --- | --- |
| 本机 Tomcat9 命令行部署，局域网访问 | **采用** | 本机已具备 JDK8、MySQL5.6、Tomcat9，可脱离 IDE 直接用 `startup.bat` 启动；手机或另一台电脑连接同一 WiFi，通过 `http://本机局域网IP:8080/campus-lost-found/` 访问，满足“外部访问并在地址栏可见 URL”的要求。 |
| Docker 容器化部署 | 未采用（保留草稿） | 本机未安装 Docker Desktop，也未安装 WSL2，当前环境不具备容器运行条件；仓库内附 `Dockerfile` 与 `docker-compose.yml` 草稿，待具备 Docker 环境后可直接使用。 |
| 云服务器部署 | 未采用 | 无可用云服务器 IP 与 SSH 凭据，课程实验阶段不具备条件。 |

## 二、环境要求

- JDK 8（`JAVA_HOME` 指向 JDK8 安装目录）
- Maven 3.6+（也可直接使用 IDEA 内置 Maven）
- Tomcat 9.0.x（端口默认 8080）
- MySQL 5.6 或 8.x，已创建可访问的数据库账号
- 浏览器（Chrome / Edge 等）

## 三、命令级部署步骤

### 1. 初始化数据库

在 MySQL 中执行建库、建表与演示数据脚本：

```bash
mysql -u root -p < sql/init.sql
```

脚本会重建 `lost_found_db` 库及 `user`、`item`、`claim` 三张表，并写入两个演示账号：

- `admin / 123456`：发布者（管理员）
- `student / 123456`：普通用户

> 库内 `user.password` 保存的是口令的 SHA-256 加盐散列（`saltHex:hashHex`，由 `util/PasswordUtil` 生成与比对），不存储明文；重新初始化脚本后演示口令仍为 `123456`。

### 2. 构建 WAR 包

在项目根目录执行（需先配置好 JDK8 与 Maven）：

```bash
mvn clean package -DskipTests
```

构建产物位于：`target/campus-lost-found.war`。

### 3. 部署到 Tomcat9

将 WAR 包复制到 Tomcat 的 `webapps/` 目录：

```bash
# Windows 示例
copy target\campus-lost-found.war  D:\tomcat\apache-tomcat-9.0.121\webapps\
```

### 4. 命令行启动 Tomcat9

启动前先确认两个环境变量（`CATALINA_HOME` 指向 Tomcat 根目录，`JAVA_HOME` 指向 JDK8），再执行启动脚本：

```bash
# Windows PowerShell
$env:JAVA_HOME="D:\jdk1.8.0"
$env:CATALINA_HOME="D:\tomcat\apache-tomcat-9.0.121"
D:\tomcat\apache-tomcat-9.0.121\bin\startup.bat
```

### 5. 验证部署

- 本机访问：<http://localhost:8080/campus-lost-found/items>，未登录会被 `LoginFilter` 拦截并跳转到 `/login` 登录页。
- 用 `admin/123456` 或 `student/123456` 登录，可看到物品列表、认领申请与审核页面。
- 查看 Tomcat 控制台 / `logs/catalina.*.log`，确认 `campus-lost-found.war` 部署完成、无异常堆栈。

## 四、局域网外部访问

1. 查询本机局域网 IPv4 地址（Windows）：

   ```bash
   ipconfig
   ```

   在“无线局域网适配器 WLAN”或“以太网适配器”下找到 IPv4 地址，例如 `192.168.x.x`。

2. 确保访问设备（手机 / 另一台电脑）与本机连接**同一 WiFi / 局域网**。

3. 在外部设备浏览器地址栏访问：

   ```
   http://192.168.x.x:8080/campus-lost-found/items
   ```

4. 若外部设备无法访问，检查：Windows 防火墙是否放行 8080 端口；Tomcat 是否监听 `0.0.0.0:8080`（默认监听所有网卡）；两端是否在同一网段。

## 五、部署过程中的非预期问题与排查记录

### 问题：首次命令行启动 Tomcat 报 “The CATALINA_HOME environment variable is not defined correctly”

- **现象**：直接运行 `bin/startup.bat`，脚本提示 `CATALINA_HOME` 未正确定义，Tomcat 没有启动。
- **排查**：`startup.bat` / `catalina.bat` 需要通过 `CATALINA_HOME` 定位 Tomcat 安装目录；当前命令行会话没有继承该变量，脚本也未能自动推断。
- **解决**：启动前在当前会话显式设置：

  ```powershell
  $env:CATALINA_HOME="D:\tomcat\apache-tomcat-9.0.121"
  $env:JAVA_HOME="D:\jdk1.8.0"
  ```

  再执行 `startup.bat`，控制台正常打印 `Using CATALINA_HOME: ...`，8080 端口开始监听。
- **经验**：脱离 IDE 用命令行启动 Tomcat 时，`JAVA_HOME` 与 `CATALINA_HOME` 必须在同一命令行会话内生效；可在系统环境变量中永久配置，避免每次手动设置。

## 五附、常见故障分支排查

| 故障现象 | 可能原因 | 排查与处理 |
| --- | --- | --- |
| 启动报端口 8080 占用 / `BindException` | 8080 被其他进程或旧 Tomcat 实例占用 | `netstat -ano \| findstr 8080` 找到占用 PID 并结束；或修改 `conf/server.xml` 的 `Connector port`，并同步访问端口。 |
| 页面报数据库连接失败 / 健康检查 `db:DOWN` | MySQL 未启动、库名/账号/口令不对、网络不通 | 先确认 MySQL 服务在运行；核对 `src/main/resources/db.properties`（或环境变量 `DB_URL/DB_USERNAME/DB_PASSWORD`）；用同一账号口令在客户端连通 `lost_found_db`。 |
| 部署后类缺失 / 命名空间报错 | Tomcat 版本与依赖不匹配（误用 Tomcat10+ 或 `jakarta.*`） | 本项目固定 Tomcat9 + `javax.*`；确认容器为 9.0.x，`javax.servlet-api` 为 `provided`，未引入 `jakarta.servlet.*`。 |
| WAR 放入 webapps 后目录未解压、访问 404 | WAR 未被自动解压或上下文路径不符 | 查看 `logs/catalina.*.log` 是否有部署记录；等待自动解压完成，或删除已解压目录后重新复制 WAR；核对访问路径 `/campus-lost-found/...`。 |
| 上下文路径错误 / 找不到应用 | WAR 名称与上下文路径不一致 | 上下文默认为 WAR 文件名（去掉 `.war`），即 `/campus-lost-found`；访问路径必须带该上下文，不要直接用根路径 `/`。 |
| 健康检查接口返回 503 | 数据库不可达 | 按“数据库连接失败”分支排查；应用本身已启动时 `/health` 的 `app` 仍为 `UP`，仅 `db` 为 `DOWN`。 |

## 六、容器化草稿（未在本机实测）

仓库根目录提供 `Dockerfile`（应用镜像）与 `docker-compose.yml`（应用 + MySQL 编排草稿）。由于本机未安装 Docker / WSL2，本实验未实际运行容器；后续具备 Docker 环境时可参照草稿构建。

## 七、AI 部署建议评估

| AI 给出的部署建议 | 是否采纳 | 判断依据 |
| --- | --- | --- |
| 将数据库连接参数（账号、密码、URL）从代码硬编码改为外置配置（环境变量或外部 `properties` 文件），按环境切换。 | **已采纳并落地（实验七加固）** | 符合十二要素应用的配置外置原则；`DBUtil` 按“环境变量 `DB_URL/DB_USERNAME/DB_PASSWORD` → `db.properties` → 默认值兜底”读取，模板见 `config/db.properties.template`，本机配置 `src/main/resources/db.properties` 已加入 `.gitignore` 不入库。 |
| 用 Docker Compose 一键编排“应用容器 + MySQL 容器”，实现多容器一键拉起。 | **本次不采纳** | 本机未安装 Docker Desktop 与 WSL2，也无云服务器环境，当前课程实验条件不具备；仅保留 `Dockerfile` / `compose` 草稿备用，不在本次部署中执行。 |

## 八、部署工件清单

| 工件 | 仓库路径 | 说明 |
| --- | --- | --- |
| 部署文档 | `DEPLOY.md` | 选型理由、命令级步骤、外部访问、故障分支排查、工件清单。 |
| 数据库初始化脚本 | `sql/init.sql` | 建库、建 `user/item/claim` 三表与演示账号、初始数据。 |
| 数据库配置模板 | `config/db.properties.template` | 连接参数模板；复制为 `src/main/resources/db.properties` 后按本机填写。 |
| 本机数据库配置 | `src/main/resources/db.properties` | 本机运行配置，含口令，已被 `.gitignore` 排除，不入库。 |
| 健康检查 | `src/main/java/com/lab/lostfound/servlet/HealthServlet.java` | `GET /health` 返回应用与数据库状态，数据库不可用返回 503。 |
| 部署后验证脚本 | `scripts/verify-deploy.ps1` | 检查 WAR、8080 端口、`/health` 接口并输出状态。 |
| 容器化草稿 | `Dockerfile`、`docker-compose.yml` | 应用镜像与应用 + MySQL 编排草稿，本机未实测。 |
| 构建配置 | `pom.xml` | war 打包，JavaEE8 `javax.servlet-api`（provided）、JSTL、MySQL 驱动。 |
