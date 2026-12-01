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
        .wrap { max-width: 1100px; margin: 0 auto; padding: 34px 20px; }
        .card { background: #fff; border-radius: 14px; box-shadow: 0 8px 28px rgba(40,80,140,.10); padding: 28px 32px; }
        .nav { display: flex; flex-wrap: wrap; gap: 16px; align-items: center; margin-bottom: 18px; }
        .nav a { color: #2f6fed; text-decoration: none; font-size: 14px; }
        .nav .me { margin-left: auto; color: #5a6b80; font-size: 13.5px; }
        .head { display: flex; justify-content: space-between; align-items: flex-start; gap: 16px; margin-bottom: 18px; }
        h1 { margin: 0 0 6px; font-size: 23px; color: #1f4e79; }
        .sub { color: #8a94a6; font-size: 13px; }
        .btn { display: inline-block; background: #2f6fed; color: #fff !important; text-decoration: none; padding: 10px 18px; border-radius: 8px; font-size: 14px; white-space: nowrap; }
        .btn:hover { background: #245bd0; }
        .btn-sm { display: inline-block; background: #2f6fed; color: #fff !important; text-decoration: none; padding: 6px 13px; border-radius: 7px; font-size: 12.5px; white-space: nowrap; }
        .ok { background: #e8f7ee; border: 1px solid #b7e4c7; color: #1e7d43; padding: 11px 16px; border-radius: 8px; font-size: 14px; margin-bottom: 16px; }
        .meta { color: #5a6b80; font-size: 14px; margin-bottom: 12px; }
        .meta b { color: #1f4e79; }
        table { width: 100%; border-collapse: collapse; font-size: 12.5px; }
        th, td { border: 1px solid #e3e9f2; padding: 9px 8px; text-align: left; vertical-align: middle; word-break: break-word; }
        th { background: #eaf1fb; color: #1f4e79; font-weight: 700; white-space: nowrap; }
        tbody tr:nth-child(even) td { background: #f8fbff; }
        td.name { font-weight: 600; color: #22303f; }
        td.time { color: #7a8699; white-space: nowrap; font-size: 12px; }
        .tag { display: inline-block; padding: 3px 9px; border-radius: 20px; font-size: 12px; font-weight: 700; white-space: nowrap; }
        .tag.lost { background: #fdecea; color: #d64545; }
        .tag.found { background: #e8f7ee; color: #1e7d43; }
        .st { display: inline-block; padding: 3px 10px; border-radius: 20px; font-size: 12px; font-weight: 700; white-space: nowrap; }
        .st.open { background: #eaf1fb; color: #1f4e79; }
        .st.claimed { background: #fff4e0; color: #b8860b; }
        .st.done { background: #e8f7ee; color: #1e7d43; }
        .self { color: #9aa6b5; font-size: 12px; }
        .empty { text-align: center; color: #9aa6b5; padding: 34px 0 !important; }
        .search { display: flex; flex-wrap: wrap; gap: 10px; align-items: center; margin-bottom: 16px; }
        .search input[type=text] { padding: 9px 12px; border: 1px solid #d3dce8; border-radius: 8px; font-size: 13.5px; font-family: inherit; color: #2c3e50; background: #fff; min-width: 200px; }
        .search select { padding: 9px 10px; border: 1px solid #d3dce8; border-radius: 8px; font-size: 13.5px; font-family: inherit; color: #2c3e50; background: #fff; }
        .foot { margin-top: 18px; color: #8a94a6; font-size: 12.5px; line-height: 1.7; }
    </style>
</head>
<body>
<div class="wrap">
    <div class="card">
        <div class="nav">
            <a href="${pageContext.request.contextPath}/items">物品列表</a>
            <a href="${pageContext.request.contextPath}/myclaims">我的认领</a>
            <a href="${pageContext.request.contextPath}/myitems">我的发布</a>
            <span class="me">当前用户：<c:out value="${loginUser.nickname}"/>（<c:out value="${loginUser.username}"/>） · <a href="${pageContext.request.contextPath}/logout">退出登录</a></span>
        </div>

        <div class="head">
            <div>
                <h1>校园失物招领管理系统</h1>
                <div class="sub">实验五 · 核心业务闭环（JavaEE8 / JSTL-EL / JDBC / MySQL / Tomcat9）</div>
            </div>
            <a class="btn" href="${pageContext.request.contextPath}/items/add">+ 发布失物 / 招领</a>
        </div>

        <c:if test="${param.msg == 'ok' or param.msg == 'login'}">
            <div class="ok">
                <c:choose>
                    <c:when test="${param.msg == 'login'}">登录成功，欢迎回来。</c:when>
                    <c:otherwise>发布成功，信息已加入列表。</c:otherwise>
                </c:choose>
            </div>
        </c:if>

        <form method="get" action="${pageContext.request.contextPath}/items" class="search">
            <input type="text" name="keyword" value="<c:out value='${keyword}'/>" placeholder="按物品名称关键词搜索">
            <select name="type">
                <option value="">全部类型</option>
                <option value="lost" <c:if test="${selType == 'lost'}">selected</c:if>>失物</option>
                <option value="found" <c:if test="${selType == 'found'}">selected</c:if>>招领</option>
            </select>
            <select name="category">
                <option value="">全部分类</option>
                <option value="证件" <c:if test="${selCategory == '证件'}">selected</c:if>>证件</option>
                <option value="电子" <c:if test="${selCategory == '电子'}">selected</c:if>>电子</option>
                <option value="书籍" <c:if test="${selCategory == '书籍'}">selected</c:if>>书籍</option>
                <option value="生活用品" <c:if test="${selCategory == '生活用品'}">selected</c:if>>生活用品</option>
                <option value="其他" <c:if test="${selCategory == '其他'}">selected</c:if>>其他</option>
            </select>
            <button class="btn-sm" type="submit">查询</button>
            <a class="btn-sm" style="background:#eef2f7;color:#445 !important;" href="${pageContext.request.contextPath}/items">重置</a>
        </form>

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
                <th>发布者</th>
                <th>状态</th>
                <th>发布时间</th>
                <th>操作</th>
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
                    <td><c:out value="${it.publisher}"/></td>
                    <td>
                        <c:choose>
                            <c:when test="${it.status == 'open'}"><span class="st open">待处理</span></c:when>
                            <c:when test="${it.status == 'claimed'}"><span class="st claimed">已认领待审核</span></c:when>
                            <c:otherwise><span class="st done">已完成</span></c:otherwise>
                        </c:choose>
                    </td>
                    <td class="time"><c:out value="${it.createTime}"/></td>
                    <td>
                        <c:choose>
                            <c:when test="${it.status == 'open' and it.publisher ne loginUser.username}">
                                <a class="btn-sm" href="${pageContext.request.contextPath}/claims/apply?itemId=${it.id}">认领</a>
                            </c:when>
                            <c:when test="${it.publisher eq loginUser.username}">
                                <span class="self">我发布的</span>
                            </c:when>
                            <c:otherwise><span class="self">—</span></c:otherwise>
                        </c:choose>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty itemList}">
                <tr><td colspan="10" class="empty">暂无信息，点击右上角“发布失物 / 招领”添加第一条。</td></tr>
            </c:if>
            </tbody>
        </table>

        <div class="foot">说明：本页使用 JSTL/EL（c:forEach、c:if、c:choose、c:out、fn:length）渲染；后端按 Servlet → Service → DAO 分层，数据来自 MySQL lost_found_db.item 表。</div>
    </div>
</div>
</body>
</html>
