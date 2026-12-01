# 校园失物招领管理系统（campus-lost-found）

实验四个人项目初始 MVP。技术栈固定为 **JavaEE8（`javax.*`）+ Tomcat9 + JDK8 + Maven + MySQL**，未使用 JakartaEE（`jakarta.*`）、Tomcat10+ 或 Spring Boot 3。

## 功能（初始 MVP）

- 物品列表：使用 JSTL/EL（`c:forEach`、`c:if`、`c:choose`、`c:out`、`fn:length`）渲染失物 / 招领信息，按发布时间倒序。
- 发布信息：表单新增失物 / 招领，`ItemService` 做必填与类型校验，成功后 PRG 重定向到列表，失败回显错误与已填内容。
- 分层结构：`Servlet → Service → DAO → MySQL`，统一编码过滤器 `EncodingFilter` 与统一业务异常 `BusinessException`，DAO 公共连接与异常包装抽取到 `BaseDao`。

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

## 目录结构

```
campus-lost-found/
├── pom.xml                         # Maven 依赖（Servlet4.0/JSP2.3/JSTL1.2/MySQL5.1）
├── sql/init.sql                    # 建库建表与初始数据
└── src/main/
    ├── java/com/lab/lostfound/
    │   ├── entity/Item.java        # 物品实体
    │   ├── util/DBUtil.java        # JDBC 连接
    │   ├── exception/BusinessException.java
    │   ├── dao/BaseDao.java        # DAO 基类（连接/异常包装）
    │   ├── dao/ItemDao.java
    │   ├── service/ItemService.java
    │   ├── filter/EncodingFilter.java
    │   └── servlet/ItemListServlet.java / ItemAddServlet.java
    └── webapp/
        ├── index.jsp
        ├── WEB-INF/web.xml
        └── WEB-INF/jsp/item-list.jsp / item-add.jsp
```

## 后续规划（实验五）

登录与会话、核心业务闭环（认领申请与审核、状态流转）、AI 生成代码三层审查、外部部署与 `DEPLOY.md`。
