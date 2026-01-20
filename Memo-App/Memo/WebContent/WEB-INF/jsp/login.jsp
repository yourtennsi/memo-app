<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">

<title>ログインページ</title>
</head>
<body>
<div class="loginpage">
<h2 style="font-size:45px;">ログイン</h2>
<form action="LoginServlet" method="post">
ユーザID：<input type="text" name="userId"><br>
パスワード：<input type="password" name="pass"><br>
<input type="submit" value="ログイン">
</form>
<a style="margin-left:140px;"href="index.jsp">トップへ戻る</a>

<c:if test="${not empty errorMsg}">
<p class="caution"><c:out value="${errorMsg}" /></p>
</c:if>
</div>
</body>
</html>