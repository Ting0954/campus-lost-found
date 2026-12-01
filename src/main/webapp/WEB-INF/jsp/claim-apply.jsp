<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>认领申请 - 校园失物招领</title>
    <style>
        * { box-sizing: border-box; }
        body { margin: 0; font-family: "Microsoft YaHei", "PingFang SC", Arial, sans-serif; background: #f2f5fa; color: #2c3e50; }
        .wrap { max-width: 680px; margin: 0 auto; padding: 34px 20px; }
        .card { background: #fff; border-radius: 14px; box-shadow: 0 8px 28px rgba(40,80,140,.10); padding: 30px 34px; }
        .head { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
        h1 { margin: 0; font-size: 22px; color: #1f4e79; }
        .link { color: #2f6fed; text-decoration: none; font-size: 14px; }
        .err { background: #fdecea; border: 1px solid #f5c6c2; color: #c0392b; padding: 11px 16px; border-radius: 8px; font-size: 14px; margin-bottom: 18px; }
        .summary { background: #f6f9ff; border: 1px solid #e3e9f2; border-radius: 10px; padding: 16px 18px; margin-bottom: 18px; }
        .summary .t { font-size: 17px; font-weight: 700; color: #22303f; margin-bottom: 8px; }
        .summary p { margin: 5px 0; font-size: 14px; color: #5a6b80; }
        .tag { display: inline-block; padding: 3px 9px; border-radius: 20px; font-size: 12px; font-weight: 700; margin-left: 6px; }
        .tag.lost { background: #fdecea; color: #d64545; }
        .tag.found { background: #e8f7ee; color: #1e7d43; }
        label { display: block; font-size: 14px; font-weight: 700; margin: 16px 0 7px; color: #34495e; }
        textarea { width: 100%; padding: 11px 13px; border: 1px solid #d3dce8; border-radius: 8px; font-size: 14px; font-family: inherit; color: #2c3e50; background: #fff; resize: vertical; min-height: 90px; }
        textarea:focus { outline: none; border-color: #2f6fed; box-shadow: 0 0 0 3px rgba(47,111,237,.12); }
        .actions { display: flex; gap: 12px; margin-top: 24px; }
        .btn { background: #2f6fed; color: #fff; border: none; padding: 11px 26px; border-radius: 8px; font-size: 15px; cursor: pointer; }
        .btn:hover { background: #245bd0; }
        .btn-ghost { background: #eef2f7; color: #445; text-decoration: none; padding: 11px 22px; border-radius: 8px; font-size: 15px; }
        .tip { margin-top: 16px; color: #8a94a6; font-size: 12.5px; line-height: 1.7; }
    </style>
</head>
<body>
<div class="wrap">
    <div class="card">
        <div class="head">
            <h1>提交认领申请</h1>
            <a class="link" href="${pageContext.request.contextPath}/items">返回列表</a>
        </div>

        <c:if test="${not empty error}">
            <div class="err">提交失败：<c:out value="${error}"/></div>
        </c:if>

        <c:if test="${not empty item}">
            <div class="summary">
                <div class="t">
                    <c:out value="${item.title}"/>
                    <c:choose>
                        <c:when test="${item.type == 'lost'}"><span class="tag lost">失物</span></c:when>
                        <c:otherwise><span class="tag found">招领</span></c:otherwise>
                    </c:choose>
                </div>
                <p>分类：<c:out value="${item.category}"/></p>
                <p>地点：<c:out value="${item.location}"/></p>
                <p>联系方式：<c:out value="${item.contact}"/></p>
                <c:if test="${not empty item.description}"><p>描述：<c:out value="${item.description}"/></p></c:if>
            </div>

            <form method="post" action="${pageContext.request.contextPath}/claims/apply">
                <input type="hidden" name="itemId" value="${item.id}">
                <label>认领留言（请说明物品特征、使用经历等便于核验）</label>
                <textarea name="message" placeholder="例如：这个包是我上周在图书馆丢的，内侧有写名字的便签。"><c:out value='${message}'/></textarea>
                <div class="actions">
                    <button class="btn" type="submit">提交认领申请</button>
                    <a class="btn-ghost" href="${pageContext.request.contextPath}/items">取消</a>
                </div>
            </form>
        </c:if>

        <div class="tip">申请提交后物品进入“已认领待审核”状态，由发布者在“我的发布”中通过或拒绝。</div>
    </div>
</div>
</body>
</html>
