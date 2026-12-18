<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>どこつぶ - <c:out value="${theme.name}" /></title>
<link rel="stylesheet" href="${ctx}/css/style.css">
<script src="${ctx}/js/javascript.js" defer></script>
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
		<h1>
			<c:out value="${theme.name}" />
		</h1>
		<c:if test="${not empty theme.description}">
			<p class="lead">
				<c:out value="${theme.description}" />
			</p>
		</c:if>

		<p class="nav-row">
			<a href="${ctx}/Theme">テーマ一覧に戻る</a> <a
				href="${ctx}/Main?theme=${theme.id}">更新</a>
		</p>

		<!-- 投稿フォーム -->
		<div class="card">
			<form action="${ctx}/Main" method="post">
				<input type="hidden" name="theme" value="${theme.id}">
				<div class="form-row">
					<label for="title">件名</label> <input type="text" id="title"
						name="title" maxlength="100">
				</div>
				<div class="form-row">
					<label for="text">つぶやき</label>
					<textarea id="text" name="text" rows="4"></textarea>
				</div>
				<input type="submit" value="書き込む">
			</form>
		</div>

		<!-- リクエストスコープにエラーメッセージがある場合は表示 -->
		<c:if test="${not empty errorMsg}">
			<p class="error">
				<c:out value="${errorMsg}" />
			</p>
		</c:if>

		<h2>つぶやき一覧</h2>

		<c:if test="${empty mutterList}">
			<p class="empty">まだつぶやきがありません。</p>
		</c:if>

		<c:forEach var="mutter" items="${mutterList}" varStatus="status">
			<div class="mutter">
				<!-- 1行目: 番号 名前 日時 -->
				<div class="mutter-head">
					<span class="mutter-no">${status.index + 1}</span> 名前:<span
						class="mutter-name"><c:out value="${mutter.userName}" /></span> <span
						class="mutter-date"><c:out value="${mutter.create}" /></span>
				</div>

				<!-- 2行目から: 件名と本文 -->
				<div class="mutter-body">
					<c:if test="${not empty mutter.title}">
						<div class="mutter-title">
							<c:out value="${mutter.title}" />
						</div>
					</c:if>
					<p class="mutter-text"><c:out value="${mutter.text}" /></p>
				</div>

				<div class="mutter-actions">
					<!-- いいねボタン(押すと非同期で更新) -->
					<button type="button"
						class="like-btn ${mutter.likeMe ? 'liked' : ''}"
						data-id="${mutter.id}" data-url="${ctx}/Like">
						<span class="heart">${mutter.likeMe ? '♥' : '♡'}</span> <span
							class="count">${mutter.likeCount}</span>
					</button>

					<!-- 自分の投稿だけ削除を表示 -->
					<c:if test="${mutter.userId == loginUser.id}">
						<form class="inline-form" action="${ctx}/DeleteMutter"
							method="post" data-confirm="削除しますか?">
							<input type="hidden" name="id" value="${mutter.id}"> <input
								type="hidden" name="theme" value="${theme.id}"> <input
								type="submit" class="btn-small btn-danger" value="削除">
						</form>
					</c:if>
				</div>

				<!-- 自分の投稿だけ修正を表示 -->
				<c:if test="${mutter.userId == loginUser.id}">
					<details>
						<summary>修正</summary>
						<form class="edit-form" action="${ctx}/EditMutter" method="post">
							<input type="hidden" name="id" value="${mutter.id}"> <input
								type="hidden" name="theme" value="${theme.id}">
							<div class="form-row">
								<label>件名</label> <input type="text" name="title"
									value="<c:out value="${mutter.title}" />">
							</div>
							<div class="form-row">
								<label>つぶやき</label>
								<textarea name="text" rows="3"><c:out
										value="${mutter.text}" /></textarea>
							</div>
							<input type="submit" class="btn-small" value="更新">
						</form>
					</details>
				</c:if>

				<!-- コメント -->
				<c:set var="comments" value="${commentMap[mutter.id]}" />
				<details class="comments" ${not empty comments ? 'open' : ''}>
					<summary>コメント(${empty comments ? 0 : comments.size()})</summary>

					<c:forEach var="cm" items="${comments}">
						<div class="comment">
							<span class="comment-name"><c:out value="${cm.userName}" /></span>
							<c:out value="${cm.text}" />
							<small>(<c:out value="${cm.create}" />)
							</small>
							<c:if test="${cm.userId == loginUser.id || loginUser.admin}">
								<form class="inline-form" action="${ctx}/DeleteComment"
									method="post" data-confirm="コメントを削除しますか?">
									<input type="hidden" name="theme" value="${theme.id}">
									<input type="hidden" name="id" value="${cm.id}"> <input
										type="submit" class="btn-small btn-danger" value="削除">
								</form>
							</c:if>
						</div>
					</c:forEach>

					<form class="comment-form" action="${ctx}/AddComment" method="post">
						<input type="hidden" name="theme" value="${theme.id}"> <input
							type="hidden" name="mutterId" value="${mutter.id}"> <input
							type="text" name="text" maxlength="500" placeholder="コメントを書く">
						<input type="submit" class="btn-small" value="コメント">
					</form>
				</details>
			</div>
		</c:forEach>
	</main>

</body>
</html>
