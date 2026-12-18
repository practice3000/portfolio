<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="model.User"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%
User loginUser = (User) session.getAttribute("loginUser");
%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>どこつぶ</title>
<link rel="stylesheet" href="<c:url value='/css/style.css' />">
</head>
<body>
	<div class="auth-box">
		<h1>どこつぶ</h1>
		<div class="card">
			<%
			if (loginUser != null) {
			%>
			<p>ログインに成功しました。</p>
			<p>
				ようこそ、<c:out value="${loginUser.name}" />さん
			</p>
			<p>
				<a href="Main">つぶやき投稿・一覧へ</a>
			</p>
			<%
			} else {
			%>
			<p class="error">ログインに失敗しました。</p>
			<p>
				<a href="index.jsp">トップへ</a>
			</p>
			<%
			}
			%>
		</div>
	</div>
</body>
</html>
