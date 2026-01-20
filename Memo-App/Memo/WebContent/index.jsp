<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">

<title>トップページ</title>
</head>
<body>
<div class="page-wrapper">
<c:if test="${not empty login.userId}">
<p><c:out value="${login.userId}" />さんログイン中です</p>
</c:if>

<h3>あなたのメモ</h3>
<c:forEach var="memo" items="${memoList}">
<div>
<p><strong>${memo.title}</strong>  ${memo.memo }</p>
</div>
</c:forEach>
<ul>
<li><a href="LoginServlet">ログインする</a></li>
<li><a href="RegisterServlet">ユーザの登録をする</a></li>
<li><a href="MemoRegisterServlet">メモ内容を登録する</a></li>
</ul>
<a style="margin-left:220px;"href="LogoutServlet">ログアウトする</a><br>
</div>
</body>
</html>