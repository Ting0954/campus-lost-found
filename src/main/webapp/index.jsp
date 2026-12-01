<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%-- 根路径直接重定向到物品列表 --%>
<% response.sendRedirect(request.getContextPath() + "/items"); %>
