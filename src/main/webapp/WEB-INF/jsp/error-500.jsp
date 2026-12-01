<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>系统异常 - 校园失物招领</title>
    <style>
        * { box-sizing: border-box; }
        body { margin: 0; font-family: "Microsoft YaHei", "PingFang SC", Arial, sans-serif; background: #f2f5fa; color: #2c3e50; }
        .wrap { max-width: 480px; margin: 0 auto; padding: 70px 20px; }
        .card { background: #fff; border-radius: 14px; box-shadow: 0 8px 28px rgba(40,80,140,.10); padding: 36px 34px; text-align: center; }
        .code { font-size: 42px; font-weight: 800; color: #c0392b; margin: 0 0 8px; }
        .msg { color: #5a6b80; font-size: 15px; line-height: 1.8; margin-bottom: 22px; }
        .btn { display: inline-block; background: #2f6fed; color: #fff !important; text-decoration: none; padding: 10px 22px; border-radius: 8px; font-size: 14px; }
    </style>
</head>
<body>
<div class="wrap">
    <div class="card">
        <div class="code">500</div>
        <div class="msg">系统处理时出现异常，请稍后重试；若问题持续，请联系管理员。</div>
        <a class="btn" href="${pageContext.request.contextPath}/items">返回物品列表</a>
    </div>
</div>
</body>
</html>
