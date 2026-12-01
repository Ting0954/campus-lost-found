# 校园失物招领管理系统（campus-lost-found）

面向校园场景的失物 / 招领信息发布、认领申请与发布者审核闭环应用，包含登录会话、物品列表与发布、认领申请与审核、我的认领 / 我的发布等功能。

课程实验个人项目。技术栈固定为 **JavaEE8（`javax.*`）+ Tomcat9 + JDK8 + Maven + MySQL**，未使用 JakartaEE（`jakarta.*`）、Tomcat10+ 或 Spring Boot 3。

## 功能

### 物品信息
- 物品列表：JSTL/EL（`c:forEach`、`c:if`、`c:choose`、`c:out`、`fn:length`）渲染失物 / 招领信息，按发布时间倒序；支持按标题关键词、类型、分类组合筛选。
- 发布信息：表单新增失物 / 招领，`ItemService` 做必填、类型与分类白名单校验，成功后 PRG 重定向到列表，失败回显错误与已填内容。

### 登录与会话
- 账号密码登录，登录用户写入 Session，会话 30 分钟无操作自动失效；`LoginFilter` 拦截除 `/login`、`/logout`、`/health` 外的所有请求，未登录跳转登录页。
- 口令以 SHA-256 加盐散列存储（`PasswordUtil`，格式 `saltHex:hashHex`），数据库不保存明文；登录使用常量时间比对。
- 演示账号：`admin/123456`（发布者）、`student/123456`（普通用户）。

### 异常与错误页
- 未捕获异常 / HTTP 500 跳系统异常页，404 跳页面缺失页；业务校验错误仍由对应表单页回显。

### 认领闭环
- 普通用户可对他人发布、处于 `open` 状态的物品提交认领申请并填写留言。
- 发布者在“我的发布”对待审核申请进行通过 / 拒绝：通过后物品置 `done`，拒绝后物品回到 `open`。
- 业务规则：未登录不可申请；不能认领自己发布的物品；非 `open` 状态不可重复申请；同一物品同时最多一条待审核申请；只能审核自己发布的物品。

### 分层与异常
- `Servlet → Service → DAO → MySQL` 分层；统一编码过滤器 `EncodingFilter`、统一业务异常 `BusinessException`；DAO 公共连接与异常包装抽取到 `BaseDao`。

## 本地运行

1. 初始化数据库（MySQL 5.6 / 8.x 兼容）：

   ```bash
   mysql -u root -p < sql/init.sql
   ```

2. 构建 WAR（JDK8 + Maven）：

   ```bash
   mvn clean package
   ```

3. 部署：将 `target/campus-lost-found.war` 复制到 Tomcat9 的 `webapps/` 目录，启动 Tomcat9。
4. 浏览器访问：<http://localhost:8080/campus-lost-found/items>
5. 健康检查：访问 <http://localhost:8080/campus-lost-found/health>，无需登录，返回 `{"app":"UP","db":"UP",...}` 形式的应用与数据库状态；数据库不可用时返回 503。也可在项目根目录运行 `scripts/verify-deploy.ps1` 自动检查 WAR、8080 端口与健康检查接口。

详细命令级部署步骤、局域网外部访问与排障记录见 [DEPLOY.md](DEPLOY.md)。

## 配对部署验证

本轮课程未固定配对，未取得搭档的 GitHub 仓库与 `DEPLOY.md`，也未收到搭档在本仓库上的部署记录、issue 链接或签名截图；因此本项目尚未经搭档或教师独立部署验证。待取得配对信息后，在此补充“本项目已由 [搭档姓名] 在 [环境] 中独立部署成功”及对应链接 / 截图。

## 目录结构

```
campus-lost-found/
├── pom.xml                         # Maven 依赖（Servlet4.0/JSP2.3/JSTL1.2/MySQL5.1）
├── sql/init.sql                    # 建库建表与初始数据（user/item/claim 三表）
├── DEPLOY.md                       # 部署方式选型、命令级步骤、外部访问、故障分支与工件清单
├── Dockerfile                      # 应用镜像草稿（本机未安装 Docker，未实测）
├── docker-compose.yml              # 应用 + MySQL 编排草稿
├── config/db.properties.template    # 数据库连接配置模板（入库）
├── scripts/verify-deploy.ps1       # 部署后验证脚本：检查 WAR、端口与健康检查
└── src/main/
    ├── java/com/lab/lostfound/
    │   ├── entity/Item.java / User.java / Claim.java
    │   ├── util/DBUtil.java        # JDBC 连接（环境变量 > db.properties > 默认值）
    │   ├── util/PasswordUtil.java   # 口令 SHA-256 加盐散列与比对
    │   ├── constant/ItemConstants.java # 类型/状态/角色/分类白名单常量
    │   ├── exception/BusinessException.java
    │   ├── dao/BaseDao.java / ItemDao.java / UserDao.java / ClaimDao.java
    │   ├── service/ItemService.java / UserService.java / ClaimService.java
    │   ├── filter/EncodingFilter.java / LoginFilter.java
    │   └── servlet/
    │       ├── ItemListServlet.java / ItemAddServlet.java
    │       ├── LoginServlet.java / LogoutServlet.java
    │       ├── ClaimApplyServlet.java / ClaimReviewServlet.java
    │       ├── MyClaimsServlet.java / MyItemsServlet.java
    │       └── HealthServlet.java  # GET /health 健康检查
    └── webapp/
        ├── index.jsp
        ├── WEB-INF/web.xml
        └── WEB-INF/jsp/
            ├── item-list.jsp / item-add.jsp
            ├── login.jsp
            ├── claim-apply.jsp / my-claims.jsp / my-items.jsp
```
