<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%@ page import="model.User" %>
    
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<%
User loginUser = (User) session.getAttribute("loginUser");
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>どこつぶ</title>
<link rel="stylesheet" href="<c:url value='/css/style.css' />">
</head>
<body>
<h1>どこつぶログイン</h1>
<% if(loginUser != null){ %>
<p>ログインに成功しました</p>
<p>ようこそ、<c:out value="${loginUser.name}" />さん</p>
<a href="Main">つぶやき投稿・一覧へ</a><br>
<% } else { %>
<p>ログインに失敗しました</p>
<a href="index.jsp" > トップへ</a>
<% } %>
</body>
</html>