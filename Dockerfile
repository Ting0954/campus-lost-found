# ============================================================
# 应用镜像草稿（本机未安装 Docker，未实际构建，仅作备用）
# 构建前先执行：mvn clean package -DskipTests
# 镜像：Tomcat9 + JDK8，与课程 JavaEE8 / javax.* 技术栈一致
# ============================================================
FROM tomcat:9.0-jdk8

LABEL maintainer="campus-lost-found"

# 复制已构建的 WAR 到 Tomcat webapps 目录
COPY target/campus-lost-found.war /usr/local/tomcat/webapps/

# Tomcat 默认端口
EXPOSE 8080

CMD ["catalina.sh", "run"]
