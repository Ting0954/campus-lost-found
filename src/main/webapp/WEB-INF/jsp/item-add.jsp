<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>发布信息 - 校园失物招领</title>
    <style>
        * { box-sizing: border-box; }
        body { margin: 0; font-family: "Microsoft YaHei", "PingFang SC", Arial, sans-serif; background: #f2f5fa; color: #2c3e50; }
        .wrap { max-width: 680px; margin: 0 auto; padding: 34px 20px; }
        .card { background: #fff; border-radius: 14px; box-shadow: 0 8px 28px rgba(40,80,140,.10); padding: 30px 34px; }
        .head { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
        h1 { margin: 0; font-size: 22px; color: #1f4e79; }
        .link { color: #2f6fed; text-decoration: none; font-size: 14px; }
        .err { background: #fdecea; border: 1px solid #f5c6c2; color: #c0392b; padding: 11px 16px; border-radius: 8px; font-size: 14px; margin-bottom: 18px; }
        label { display: block; font-size: 14px; font-weight: 700; margin: 16px 0 7px; color: #34495e; }
        .req { color: #d64545; }
        input[type=text], select, textarea { width: 100%; padding: 11px 13px; border: 1px solid #d3dce8; border-radius: 8px; font-size: 14px; font-family: inherit; color: #2c3e50; background: #fff; }
        input[type=text]:focus, select:focus, textarea:focus { outline: none; border-color: #2f6fed; box-shadow: 0 0 0 3px rgba(47,111,237,.12); }
        textarea { resize: vertical; min-height: 84px; }
        .radio-row { display: flex; gap: 22px; }
        .radio { font-weight: 400; font-size: 14px; display: flex; align-items: center; gap: 7px; margin: 0; cursor: pointer; }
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
            <h1>发布失物 / 招领信息</h1>
            <a class="link" href="${pageContext.request.contextPath}/items">返回列表</a>
        </div>

        <c:if test="${not empty error}">
            <div class="err">提交失败：<c:out value="${error}"/></div>
        </c:if>

        <form method="post" action="${pageContext.request.contextPath}/items/add">
            <label>物品名称 <span class="req">*</span></label>
            <input type="text" name="title" value="<c:out value='${form.title}'/>" placeholder="例如：黑色双肩背包">

            <label>类型 <span class="req">*</span></label>
            <div class="radio-row">
                <label class="radio"><input type="radio" name="type" value="lost"
                    <c:if test="${empty form.type or form.type == 'lost'}">checked</c:if>> 我丢失了（失物）</label>
                <label class="radio"><input type="radio" name="type" value="found"
                    <c:if test="${form.type == 'found'}">checked</c:if>> 我捡到了（招领）</label>
            </div>

            <label>分类</label>
            <select name="category">
                <option value="证件" <c:if test="${form.category == '证件'}">selected</c:if>>证件</option>
                <option value="电子" <c:if test="${form.category == '电子'}">selected</c:if>>电子</option>
                <option value="书籍" <c:if test="${form.category == '书籍'}">selected</c:if>>书籍</option>
                <option value="生活用品" <c:if test="${form.category == '生活用品'}">selected</c:if>>生活用品</option>
                <option value="其他" <c:if test="${empty form.category or form.category == '其他'}">selected</c:if>>其他</option>
            </select>

            <label>丢失 / 拾获地点 <span class="req">*</span></label>
            <input type="text" name="location" value="<c:out value='${form.location}'/>" placeholder="例如：图书馆三楼自习区">

            <label>联系方式 <span class="req">*</span></label>
            <input type="text" name="contact" value="<c:out value='${form.contact}'/>" placeholder="例如：手机号 / 微信号">

            <label>物品描述</label>
            <textarea name="description" placeholder="补充颜色、品牌、明显特征等（选填）"><c:out value='${form.description}'/></textarea>

            <div class="actions">
                <button class="btn" type="submit">保存发布</button>
                <a class="btn-ghost" href="${pageContext.request.contextPath}/items">取消</a>
            </div>
            <div class="tip">提交后由 ItemAddServlet 调用 ItemService 校验，通过 ItemDao 写入 MySQL；校验失败会在本页回显错误与已填内容。</div>
        </form>
    </div>
</div>
</body>
</html>
