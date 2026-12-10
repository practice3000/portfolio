<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<c:set var="ctx" value="${pageContext.request.contextPath}" />

<!-- 
Lv5で複数のテーマや作品別に投稿できるようにする。Xのリプのようなコメント機能を入れる
新しくいくつかのファイルを追加
MutterにTheme_IDを追加してIDでつぶやきを管理して〇番目のつぶやきにコメントと管理する
 -->

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>テーマ一覧</title>
<style>
:root {
	--bg: #f0f9ff;
	--border: #bae6fd;
	--primary: #0284c7;
	--primary-dark: #0369a1;
	--accent: #38bdf8;
	--text: #0c4a6e;
	--muted: #4b6f86;
}

* {
	box-sizing: border-box;
}

body {
	margin: 0;
	font-family: "Hiragino Kaku Gothic ProN", "Hiragino Sans", "Yu Gothic",
		Meiryo, sans-serif;
	background: var(--bg);
	color: var(--text);
	line-height: 1.7;
}

.header {
	background: linear-gradient(135deg, #7dd3fc, #38bdf8);
	padding: 12px 20px;
	box-shadow: 0 2px 8px rgba(2, 132, 199, 0.15);
}

.header .inner {
	max-width: 880px;
	margin: 0 auto;
	display: flex;
	align-items: center;
	justify-content: space-between;
	flex-wrap: wrap;
	gap: 8px;
}

.header .title {
	font-size: 1.3rem;
	font-weight: 700;
	color: #083344;
}

.header .nav {
	display: flex;
	align-items: center;
	gap: 8px;
	flex-wrap: wrap;
}

.header .who {
	color: #083344;
	font-size: 0.9rem;
}

.header a {
	padding: 4px 14px;
	border-radius: 999px;
	background: rgba(255, 255, 255, 0.6);
	color: #075985;
	text-decoration: none;
	font-size: 0.9rem;
}

.header a:hover {
	background: #ffffff;
}

.container {
	max-width: 880px;
	margin: 28px auto;
	padding: 0 16px;
}

h1 {
	margin: 0 0 4px;
	font-size: 1.6rem;
	color: var(--primary-dark);
}

h3 {
	margin: 0 0 6px;
}

.lead {
	margin: 0 0 20px;
	color: var(--muted);
	font-size: 0.95rem;
}

.card {
	background: #ffffff;
	border: 1px solid var(--border);
	border-radius: 12px;
	padding: 16px 18px;
	box-shadow: 0 2px 8px rgba(2, 132, 199, 0.12);
	margin-bottom: 20px;
}

.form-row {
	margin-bottom: 10px;
}

.form-row label {
	display: block;
	font-weight: 600;
	font-size: 0.9rem;
	margin-bottom: 4px;
}

input[type="text"] {
	width: 100%;
	padding: 9px 12px;
	border: 1px solid var(--border);
	border-radius: 8px;
	font: inherit;
	color: var(--text);
}

input[type="text"]:focus {
	outline: 2px solid var(--accent);
	border-color: var(--accent);
}

input[type="submit"] {
	cursor: pointer;
	border: none;
	border-radius: 999px;
	padding: 8px 22px;
	background: var(--primary);
	color: #ffffff;
	font: inherit;
	font-size: 0.95rem;
}

input[type="submit"]:hover {
	background: var(--primary-dark);
}

.error {
	background: #fff1f2;
	border: 1px solid #fecdd3;
	color: #9f1239;
	padding: 10px 14px;
	border-radius: 8px;
	margin-bottom: 14px;
}

.theme-grid {
	display: grid;
	grid-template-columns: repeat(auto-fill, minmax(240px, 1fr));
	gap: 14px;
}

.theme-card {
	display: block;
	text-decoration: none;
	color: inherit;
	background: #ffffff;
	border: 1px solid var(--border);
	border-left: 6px solid var(--accent);
	border-radius: 12px;
	padding: 14px 16px;
	box-shadow: 0 2px 8px rgba(2, 132, 199, 0.12);
	transition: transform 0.15s, box-shadow 0.15s;
}

.theme-card:hover {
	transform: translateY(-3px);
	box-shadow: 0 6px 16px rgba(2, 132, 199, 0.22);
}

.theme-card h3 {
	color: var(--primary-dark);
}

.theme-card p {
	margin: 0 0 8px;
	color: var(--muted);
	font-size: 0.9rem;
}

.count {
	display: inline-block;
	background: #e0f2fe;
	color: var(--primary-dark);
	border-radius: 999px;
	padding: 1px 10px;
	font-size: 0.8rem;
}
</style>
</head>
<body>
	<div class="header">
		<div class="inner">
			<span class="title">どこつぶ</span>
			<div class="nav">
				<span class="who"><c:out value="${loginUser.name}" />さん</span>
				<c:if test="${loginUser.admin}">
					<a href="${ctx}/Admin">管理画面</a>
				</c:if>
				<a href="${ctx}/Logout">ログアウト</a>
			</div>
		</div>
	</div>

	<div class="container">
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

		<!-- テーマのカードを並べる -->
		<div class="theme-grid">
			<c:forEach var="t" items="${themeList}">
				<a class="theme-card" href="${ctx}/Main?theme=${t.id}">
					<h3>
						<c:out value="${t.name}" />
					</h3>
					<p>
						<c:out value="${t.description}" />
					</p> <span class="count">投稿 ${t.postCount}件</span>
				</a>
			</c:forEach>
		</div>
	</div>
</body>
</html>

