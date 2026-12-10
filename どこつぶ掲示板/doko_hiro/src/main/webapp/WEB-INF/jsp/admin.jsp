<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>管理画面</title>
<link rel="stylesheet" href="<c:url value='/css/style.css' />">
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

/* 上のバー */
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

/* 中身 */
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

.lead {
	margin: 0 0 20px;
	color: var(--muted);
	font-size: 0.95rem;
}

/* メニューのカード */
.menu {
	display: grid;
	grid-template-columns: repeat(auto-fit, minmax(260px, 1fr));
	gap: 16px;
}

.menu a {
	display: block;
	padding: 20px 22px;
	background: #ffffff;
	border: 1px solid var(--border);
	border-left: 8px solid var(--accent);
	border-radius: 12px;
	text-decoration: none;
	color: var(--text);
	box-shadow: 0 2px 8px rgba(2, 132, 199, 0.12);
	transition: transform 0.15s, box-shadow 0.15s, background 0.15s;
}

.menu a:hover {
	transform: translateY(-3px);
	background: #f7fcff;
	box-shadow: 0 6px 16px rgba(2, 132, 199, 0.22);
}

.menu .name {
	font-size: 1.2rem;
	font-weight: 700;
	color: var(--primary-dark);
}

.menu .desc {
	margin-top: 4px;
	font-size: 0.9rem;
	color: var(--muted);
}

.back {
	margin-top: 24px;
}

.back a {
	color: var(--primary-dark);
}
</style>
</head>
<body>
	<h1>管理画面</h1>
	<ul>
		<li><a href="${pageContext.request.contextPath}/Admin/Users">ユーザー管理</a></li>
		<li><a href="${pageContext.request.contextPath}/Admin/Mutters">投稿管理</a></li>
	</ul>
	<a href="${pageContext.request.contextPath}/Main">どこつぶに戻る</a>
</body>
</html>