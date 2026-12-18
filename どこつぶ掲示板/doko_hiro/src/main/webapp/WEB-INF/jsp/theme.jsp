<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<%--
Lv5で複数のテーマや作品別に投稿できるようにする。Xのリプのようなコメント機能を入れる
新しくいくつかのファイルを追加
MutterにTheme_IDを追加してIDでつぶやきを管理して〇番目のつぶやきにコメントと管理する
--%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>テーマ一覧</title>
<link rel="stylesheet" href="${ctx}/css/style.css">
</head>
<body>
	<header class="site-header">
		<div class="inner">
			<a class="site-title" href="${ctx}/Theme">どこつぶ</a>
			<nav class="site-nav">
				<span class="who"><c:out value="${loginUser.name}" />さん</span>
				<c:if test="${loginUser.admin}">
					<a href="${ctx}/Admin">管理画面</a>
				</c:if>
				<a href="${ctx}/Logout">ログアウト</a>
			</nav>
		</div>
	</header>

	<main class="container">
		<h1>テーマ一覧</h1>
		<p class="lead">気になるテーマをえらんで、つぶやいてみましょう。</p>

		<c:if test="${not empty errorMsg}">
			<p class="error">
				<c:out value="${errorMsg}" />
			</p>
		</c:if>

		<!-- テーマを追加するフォーム -->
		<div class="card">
			<h3>テーマを追加する</h3>
			<form action="${ctx}/Theme" method="post">
				<div class="form-row">
					<label for="tname">テーマの名前</label> <input type="text" id="tname"
						name="name" maxlength="50" placeholder="例:陸上競技">
				</div>
				<div class="form-row">
					<label for="tdesc">せつめい(書かなくてもOK)</label> <input type="text"
						id="tdesc" name="description" maxlength="200"
						placeholder="例:陸上競技の話をするところ">
				</div>
				<input type="submit" value="追加する">
			</form>
		</div>

		<!-- テーマを縦に並べる -->
		<c:if test="${empty themeList}">
			<p class="empty">テーマがまだありません。上のフォームから追加してください。</p>
		</c:if>
		<ul class="thread-list">
			<c:forEach var="t" items="${themeList}" varStatus="status">
				<li><a href="${ctx}/Main?theme=${t.id}"><span
						class="thread-no">${status.index + 1}:</span> <c:out
							value="${t.name}" /></a> <span class="thread-count">(${t.postCount})</span>
					<c:if test="${not empty t.description}">
						<div class="thread-desc">
							<c:out value="${t.description}" />
						</div>
					</c:if></li>
			</c:forEach>
		</ul>
	</main>
</body>
</html>
