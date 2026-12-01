<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>物品列表 - 校园失物招领</title>
    <style>
        * { box-sizing: border-box; }
        body { margin: 0; font-family: "Microsoft YaHei", "PingFang SC", Arial, sans-serif; background: #f2f5fa; color: #2c3e50; }
        .wrap { max-width: 1080px; margin: 0 auto; padding: 34px 20px; }
        .card { background: #fff; border-radius: 14px; box-shadow: 0 8px 28px rgba(40,80,140,.10); padding: 28px 32px; }
        .head { display: flex; justify-content: space-between; align-items: flex-start; gap: 16px; margin-bottom: 18px; }
        h1 { margin: 0 0 6px; font-size: 23px; color: #1f4e79; }
        .sub { color: #8a94a6; font-size: 13px; }
        .btn { display: inline-block; background: #2f6fed; color: #fff !important; text-decoration: none; padding: 10px 18px; border-radius: 8px; font-size: 14px; white-space: nowrap; }
        .btn:hover { background: #245bd0; }
        .ok { background: #e8f7ee; border: 1px solid #b7e4c7; color: #1e7d43; padding: 11px 16px; border-radius: 8px; font-size: 14px; margin-bottom: 16px; }
        .meta { color: #5a6b80; font-size: 14px; margin-bottom: 12px; }
        .meta b { color: #1f4e79; }
        table { width: 100%; border-collapse: collapse; font-size: 12.5px; }
        th, td { border: 1px solid #e3e9f2; padding: 9px 8px; text-align: left; vertical-align: middle; word-break: break-word; }
        th { background: #eaf1fb; color: #1f4e79; font-weight: 700; white-space: nowrap; }
        tbody tr:nth-child(even) td { background: #f8fbff; }
        td.name { font-weight: 600; color: #22303f; }
        td.time { color: #7a8699; white-space: nowrap; font-size: 12px; }
        td:nth-child(1), td:nth-child(2), td:nth-child(4), td:nth-child(6), td:nth-child(8) { white-space: nowrap; text-align: center; }
        .tag { display: inline-block; padding: 3px 9px; border-radius: 20px; font-size: 12px; font-weight: 700; white-space: nowrap; }
        .tag.lost { background: #fdecea; color: #d64545; }
        .tag.found { background: #e8f7ee; color: #1e7d43; }
        .status { color: #b8860b; font-size: 12.5px; white-space: nowrap; }
        .empty { text-align: center; color: #9aa6b5; padding: 34px 0 !important; }
        .foot { margin-top: 18px; color: #8a94a6; font-size: 12.5px; line-height: 1.7; }
    </style>
</head>
<body>
<div class="wrap">
    <div class="card">
        <div class="head">
            <div>
                <h1>校园失物招领管理系统</h1>
                <div class="sub">实验四 · 个人项目初始 MVP（JavaEE8 / JSTL-EL / JDBC / MySQL / Tomcat9）</div>
            </div>
            <a class="btn" href="${pageContext.request.contextPath}/items/add">+ 发布失物 / 招领</a>
        </div>

        <c:if test="${param.msg == 'ok'}">
            <div class="ok">发布成功，信息已加入列表。</div>
        </c:if>

        <div class="meta">当前共 <b>${fn:length(itemList)}</b> 条信息</div>

        <table>
            <thead>
            <tr>
                <th>ID</th>
                <th>类型</th>
                <th>物品名称</th>
                <th>分类</th>
                <th>地点</th>
                <th>联系方式</th>
                <th>发布时间</th>
                <th>状态</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${itemList}" var="it">
                <tr>
                    <td>${it.id}</td>
                    <td>
                        <c:choose>
                            <c:when test="${it.type == 'lost'}"><span class="tag lost">失物</span></c:when>
                            <c:otherwise><span class="tag found">招领</span></c:otherwise>
                        </c:choose>
                    </td>
                    <td class="name"><c:out value="${it.title}"/></td>
                    <td><c:out value="${it.category}"/></td>
                    <td><c:out value="${it.location}"/></td>
                    <td><c:out value="${it.contact}"/></td>
                    <td class="time"><c:out value="${it.createTime}"/></td>
                    <td><span class="status">待处理</span></td>
                </tr>
            </c:forEach>
            <c:if test="${empty itemList}">
                <tr><td colspan="8" class="empty">暂无信息，点击右上角“发布失物 / 招领”添加第一条。</td></tr>
            </c:if>
            </tbody>
        </table>

        <div class="foot">说明：本页使用 JSTL/EL（c:forEach、c:if、c:choose、c:out、fn:length）渲染；后端按 Servlet → Service → DAO 分层，数据来自 MySQL lost_found_db.item 表。</div>
    </div>
</div>
</body>
</html>
