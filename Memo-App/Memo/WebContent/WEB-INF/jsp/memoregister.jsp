<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">

<title>内容登録画面</title>
</head>
<body>
<div class="page-wrapper">
<h2>メモ内容登録</h2>
<form action="MemoRegisterServlet" method="post">
ユーザId:<input type="text" name="userId"><br>
タイトル：<input type="text" name="title"><br>
メモ内容：<textarea name="memo"></textarea><br>
<input type="submit" value="投稿">
</form>
<c:if test="${not empty errorMsg }">
<p class="caution"><c:out value="${errorMsg }" /></p>
</c:if>
<a style="margin-right:180px;"href="index.jsp">トップページへ</a>
</div>
</body>
</html>