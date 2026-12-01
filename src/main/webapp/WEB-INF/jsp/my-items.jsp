<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>我的发布 - 校园失物招领</title>
    <style>
        * { box-sizing: border-box; }
        body { margin: 0; font-family: "Microsoft YaHei", "PingFang SC", Arial, sans-serif; background: #f2f5fa; color: #2c3e50; }
        .wrap { max-width: 1000px; margin: 0 auto; padding: 34px 20px; }
        .card { background: #fff; border-radius: 14px; box-shadow: 0 8px 28px rgba(40,80,140,.10); padding: 28px 32px; margin-bottom: 22px; }
        .nav { display: flex; flex-wrap: wrap; gap: 16px; align-items: center; margin-bottom: 18px; }
        .nav a { color: #2f6fed; text-decoration: none; font-size: 14px; }
        .nav .me { margin-left: auto; color: #5a6b80; font-size: 13.5px; }
        h1 { margin: 0 0 6px; font-size: 23px; color: #1f4e79; }
        h2 { margin: 0 0 16px; font-size: 17px; color: #1f4e79; }
        .sub { color: #8a94a6; font-size: 13px; margin-bottom: 18px; }
        .ok { background: #e8f7ee; border: 1px solid #b7e4c7; color: #1e7d43; padding: 11px 16px; border-radius: 8px; font-size: 14px; margin-bottom: 16px; }
        .err { background: #fdecea; border: 1px solid #f5c6c2; color: #c0392b; padding: 11px 16px; border-radius: 8px; font-size: 14px; margin-bottom: 16px; }
        table { width: 100%; border-collapse: collapse; font-size: 13px; }
        th, td { border: 1px solid #e3e9f2; padding: 9px 10px; text-align: left; vertical-align: middle; word-break: break-word; }
        th { background: #eaf1fb; color: #1f4e79; font-weight: 700; white-space: nowrap; }
        tbody tr:nth-child(even) td { background: #f8fbff; }
        td.time { color: #7a8699; white-space: nowrap; font-size: 12px; }
        .tag { display: inline-block; padding: 3px 9px; border-radius: 20px; font-size: 12px; font-weight: 700; white-space: nowrap; }
        .tag.lost { background: #fdecea; color: #d64545; }
        .tag.found { background: #e8f7ee; color: #1e7d43; }
        .st { display: inline-block; padding: 3px 10px; border-radius: 20px; font-size: 12px; font-weight: 700; white-space: nowrap; }
        .st.open { background: #eaf1fb; color: #1f4e79; }
        .st.claimed { background: #fff4e0; color: #b8860b; }
        .st.done { background: #e8f7ee; color: #1e7d43; }
        .empty { text-align: center; color: #9aa6b5; padding: 30px 0 !important; }
        .ops { display: flex; gap: 8px; white-space: nowrap; }
        .btn { border: none; border-radius: 7px; padding: 7px 14px; font-size: 13px; cursor: pointer; color: #fff; }
        .btn.approve { background: #1e7d43; }
        .btn.reject { background: #d64545; }
        .btn:hover { opacity: .88; }
    </style>
</head>
<body>
<div class="wrap">
    <div class="nav">
        <a href="${pageContext.request.contextPath}/items">物品列表</a>
        <a href="${pageContext.request.contextPath}/myclaims">我的认领</a>
        <span class="me">当前用户：<c:out value="${loginUser.nickname}"/>（<c:out value="${loginUser.username}"/>） · <a href="${pageContext.request.contextPath}/logout">退出登录</a></span>
    </div>

    <div class="card">
        <h2>待审核认领申请</h2>
        <c:if test="${param.msg == 'review'}">
            <div class="ok">审核操作已完成。</div>
        </c:if>
        <c:if test="${param.msg == 'err'}">
            <div class="err">审核失败：无权审核他人物品，或该申请已被处理。</div>
        </c:if>
        <table>
            <thead>
            <tr>
                <th>物品名称</th>
                <th>类型</th>
                <th>申请人</th>
                <th>认领留言</th>
                <th>申请时间</th>
                <th>操作</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${pendingList}" var="c">
                <tr>
                    <td><c:out value="${c.itemTitle}"/></td>
                    <td>
                        <c:choose>
                            <c:when test="${c.itemType == 'lost'}"><span class="tag lost">失物</span></c:when>
                            <c:otherwise><span class="tag found">招领</span></c:otherwise>
                        </c:choose>
                    </td>
                    <td><c:out value="${c.applicant}"/></td>
                    <td><c:out value="${c.message}"/></td>
                    <td class="time"><c:out value="${c.createTime}"/></td>
                    <td class="ops">
                        <form method="post" action="${pageContext.request.contextPath}/claims/review">
                            <input type="hidden" name="claimId" value="${c.id}">
                            <input type="hidden" name="decision" value="approve">
                            <button class="btn approve" type="submit">通过</button>
                        </form>
                        <form method="post" action="${pageContext.request.contextPath}/claims/review">
                            <input type="hidden" name="claimId" value="${c.id}">
                            <input type="hidden" name="decision" value="reject">
                            <button class="btn reject" type="submit">拒绝</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty pendingList}">
                <tr><td colspan="6" class="empty">暂无待审核的认领申请。</td></tr>
            </c:if>
            </tbody>
        </table>
    </div>

    <div class="card">
        <h2>我发布的物品</h2>
        <table>
            <thead>
            <tr>
                <th>ID</th>
                <th>物品名称</th>
                <th>类型</th>
                <th>地点</th>
                <th>状态</th>
                <th>发布时间</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${itemList}" var="it">
                <tr>
                    <td>${it.id}</td>
                    <td><c:out value="${it.title}"/></td>
                    <td>
                        <c:choose>
                            <c:when test="${it.type == 'lost'}"><span class="tag lost">失物</span></c:when>
                            <c:otherwise><span class="tag found">招领</span></c:otherwise>
                        </c:choose>
                    </td>
                    <td><c:out value="${it.location}"/></td>
                    <td>
                        <c:choose>
                            <c:when test="${it.status == 'open'}"><span class="st open">待处理</span></c:when>
                            <c:when test="${it.status == 'claimed'}"><span class="st claimed">已认领待审核</span></c:when>
                            <c:otherwise><span class="st done">已完成</span></c:otherwise>
                        </c:choose>
                    </td>
                    <td class="time"><c:out value="${it.createTime}"/></td>
                </tr>
            </c:forEach>
            <c:if test="${empty itemList}">
                <tr><td colspan="6" class="empty">你还没有发布过物品。</td></tr>
            </c:if>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>
