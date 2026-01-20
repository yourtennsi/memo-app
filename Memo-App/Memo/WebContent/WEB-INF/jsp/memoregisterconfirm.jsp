<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
<title>メモ内容確認</title>
</head>
<body>
<div class="page-wrapper">
<h2 style="font-size:45px;">確認</h2>
<p style="font-size:50px;">
ユーザId:<c:out value="${memocontent.userId }" /><br>
タイトル：<c:out value="${memocontent.title }" /><br>
メモ内容：<c:out value="${memocontent.memo }" />
</p>
<p>以上でよろしいですか</p>
<form action="MemoRegisterServlet" method="post">
<input type="hidden" name="action" value="done">
<input type="submit" value="投稿">
</form>
<c:if test="${not empty errorMsg }">
<p><c:out value="${errorMsg }" /></p>
</c:if>
<a style="margin-right:170px;"href="MemoRegisterServlet">戻る</a><br>
<a style="margin-right:170px;"href="index.jsp">トップページへ</a>
</div>
</body>
</html>