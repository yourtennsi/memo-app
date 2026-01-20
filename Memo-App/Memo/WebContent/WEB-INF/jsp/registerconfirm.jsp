<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
<title>登録確認画面</title>
</head>
<body>
<div class="page-wrapper">
<h2 style="font-size:50px;">確認</h2>
<p style="font-size:45px;">
ユーザID:${user.userId}<br>
メール：${user.mail }<br>
名前：${user.name }<br>
年齢：${user.age }<br>
</p>
<p>以上でよろしいですか</p>

<form action="RegisterServlet" method="post">
<input type="hidden" name="action" value="done">
<input type="submit" value="登録">
</form>
<a style="margin-right:180px;"href="index.jsp">トップページへ</a><br>
<a style="margin-right:170px;"href="RegisterServlet">戻る</a>
</div>

</body>
</html>