package com.lab.lostfound.servlet;

import com.lab.lostfound.util.DBUtil;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 健康检查（实验七加固）：GET /health，无需登录。
 * 尝试获取数据库连接并执行 SELECT 1，返回应用与数据库状态 JSON；
 * 数据库不可用时返回 HTTP 503，便于部署后探活与脚本判断。
 */
public class HealthServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        boolean dbUp = false;
        try (Connection conn = DBUtil.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT 1")) {
            dbUp = rs.next();
        } catch (Exception e) {
            dbUp = false;
        }

        response.setContentType("application/json;charset=UTF-8");
        response.setStatus(dbUp ? HttpServletResponse.SC_OK : HttpServletResponse.SC_SERVICE_UNAVAILABLE);
        String time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        PrintWriter writer = response.getWriter();
        writer.write("{\"app\":\"UP\",\"db\":\"" + (dbUp ? "UP" : "DOWN") + "\",\"time\":\"" + time + "\"}");
        writer.flush();
    }
}
