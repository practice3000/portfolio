<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>管理画面</title>
<link rel="stylesheet" href="${ctx}/css/style.css">
</head>
<body>
	<header class="site-header">
		<div class="inner">
			<a class="site-title" href="${ctx}/Theme">どこつぶ</a>
			<nav class="site-nav">
				<span class="who"><c:out value="${loginUser.name}" />さん</span> <a
					href="${ctx}/Theme">テーマ一覧</a> <a href="${ctx}/Logout">ログアウト</a>
			</nav>
		</div>
	</header>

	<main class="container">
		<h1>管理画面</h1>
		<p class="lead">管理したいものをえらんでください。</p>

		<ul class="menu-list">
			<li><a href="${ctx}/Admin/Users">ユーザー管理</a></li>
			<li><a href="${ctx}/Admin/Mutters">投稿管理</a></li>
		</ul>

		<p class="back">
			<a href="${ctx}/Theme">どこつぶに戻る</a>
		</p>
	</main>
</body>
</html>
