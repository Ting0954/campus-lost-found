<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>登录 - 校园失物招领</title>
    <style>
        * { box-sizing: border-box; }
        body { margin: 0; font-family: "Microsoft YaHei", "PingFang SC", Arial, sans-serif; background: #f2f5fa; color: #2c3e50; }
        .wrap { max-width: 420px; margin: 0 auto; padding: 60px 20px; }
        .card { background: #fff; border-radius: 14px; box-shadow: 0 8px 28px rgba(40,80,140,.10); padding: 30px 34px; }
        h1 { margin: 0 0 6px; font-size: 22px; color: #1f4e79; }
        .sub { color: #8a94a6; font-size: 13px; margin-bottom: 18px; }
        .err { background: #fdecea; border: 1px solid #f5c6c2; color: #c0392b; padding: 11px 16px; border-radius: 8px; font-size: 14px; margin-bottom: 16px; }
        label { display: block; font-size: 14px; font-weight: 700; margin: 16px 0 7px; color: #34495e; }
        input[type=text], input[type=password] { width: 100%; padding: 11px 13px; border: 1px solid #d3dce8; border-radius: 8px; font-size: 14px; font-family: inherit; color: #2c3e50; background: #fff; }
        input:focus { outline: none; border-color: #2f6fed; box-shadow: 0 0 0 3px rgba(47,111,237,.12); }
        .btn { width: 100%; margin-top: 24px; background: #2f6fed; color: #fff; border: none; padding: 11px 26px; border-radius: 8px; font-size: 15px; cursor: pointer; }
        .btn:hover { background: #245bd0; }
        .tip { margin-top: 18px; color: #8a94a6; font-size: 12.5px; line-height: 1.8; }
    </style>
</head>
<body>
<div class="wrap">
    <div class="card">
        <h1>登录校园失物招领</h1>
        <div class="sub">登录后可发布物品、提交认领与查看审核</div>

        <c:if test="${not empty error}">
            <div class="err">登录失败：<c:out value="${error}"/></div>
        </c:if>

        <form method="post" action="${pageContext.request.contextPath}/login">
            <label>账号</label>
            <input type="text" name="username" value="<c:out value='${username}'/>" placeholder="请输入账号" autofocus>
            <label>密码</label>
            <input type="password" name="password" placeholder="请输入密码">
            <button class="btn" type="submit">登录</button>
        </form>

        <div class="tip">演示账号：admin / 123456（发布者），student / 123456（普通用户）。</div>
    </div>
</div>
</body>
</html>
