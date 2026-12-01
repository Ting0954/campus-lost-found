package com.lab.lostfound.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * JDBC 连接工具类（JavaEE8 + MySQL 5.1.x 驱动，兼容本机 MySQL 5.6 与课程 MySQL8）。
 *
 * 配置读取优先级（实验七加固：数据库参数外置）：
 *   1. 环境变量 DB_URL / DB_USERNAME / DB_PASSWORD / DB_DRIVER；
 *   2. classpath 下的 db.properties（src/main/resources/db.properties）；
 *   3. 代码内默认值兜底（仅本机演示，正式环境不得保留硬编码口令）。
 */
public final class DBUtil {

    private static final String DRIVER;
    private static final String URL;
    private static final String USERNAME;
    private static final String PASSWORD;

    static {
        Properties props = loadProperties();
        DRIVER = envOr(props, "jdbc.driver", "com.mysql.jdbc.Driver");
        URL = envOr(props, "jdbc.url",
                "jdbc:mysql://localhost:3306/lost_found_db?useUnicode=true&characterEncoding=utf8&useSSL=false");
        USERNAME = envOr(props, "jdbc.username", "root");
        PASSWORD = envOr(props, "jdbc.password", "123456");
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError("MySQL 驱动加载失败，请检查 mysql-connector-java 依赖：" + e.getMessage());
        }
    }

    private static Properties loadProperties() {
        Properties props = new Properties();
        try (InputStream in = DBUtil.class.getResourceAsStream("/db.properties")) {
            if (in != null) {
                props.load(in);
            }
        } catch (IOException e) {
            // 配置文件缺失或读取失败时，回退到环境变量与默认值
        }
        return props;
    }

    /** 环境变量优先，其次配置文件，最后默认值。 */
    private static String envOr(Properties props, String key, String def) {
        String env = System.getenv(envKey(key));
        if (env != null && !env.trim().isEmpty()) {
            return env.trim();
        }
        String value = props.getProperty(key);
        return (value != null && !value.trim().isEmpty()) ? value.trim() : def;
    }

    /** jdbc.username -> DB_USERNAME，jdbc.url -> DB_URL。 */
    private static String envKey(String key) {
        return "DB_" + key.substring(key.indexOf('.') + 1).toUpperCase();
    }

    private DBUtil() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}
