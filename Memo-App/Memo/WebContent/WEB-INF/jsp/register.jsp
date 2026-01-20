<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
<title>登録画面</title>
</head>
<body>
<div class="page-wrapper">
<h2>ユーザ登録</h2>
<form action="RegisterServlet" method="post">
ユーザID：<input type="text" name="userId"><br>
パスワード：<input type="password" name="pass"><br>
メール：<input type="text" name="mail"><br>
名前：<input type="text" name="name"><br>
年齢：<input type="text" name="age"><br>
<input type="submit" value="登録する">
</form>
<a style="margin-right:150px;" href="index.jsp">トップページへ</a>
<c:if test="${not empty errorMsg}">
<p class="caution"><c:out value="${errorMsg}" /></p>
</c:if>
</div>
</body>
</html>