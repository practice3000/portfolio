<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>投稿管理</title>
<link rel="stylesheet" href="${ctx}/css/style.css">
<script src="${ctx}/js/javascript.js" defer></script>
</head>
<body>
	<header class="site-header">
		<div class="inner">
			<a class="site-title" href="${ctx}/Theme">どこつぶ</a>
			<nav class="site-nav">
				<span class="who"><c:out value="${loginUser.name}" />さん</span> <a
					href="${ctx}/Admin">管理画面</a> <a href="${ctx}/Logout">ログアウト</a>
			</nav>
		</div>
	</header>

	<main class="container">
		<h1>投稿管理</h1>
		<p class="nav-row">
			<a href="${ctx}/Admin">管理画面に戻る</a>
		</p>
		<p class="muted">承認待ちの投稿が上に表示されます。</p>

		<div class="table-wrap">
			<table class="admin-table">
				<tr>
					<th>ID</th>
					<th>投稿者</th>
					<th>テーマ</th>
					<th>件名</th>
					<th>本文</th>
					<th>日時</th>
					<th>状態</th>
					<th>操作</th>
				</tr>
				<c:forEach var="m" items="${mutterList}">
					<tr>
						<td>${m.id}</td>
						<td><c:out value="${m.userName}" /><br> <small><c:out
									value="${m.userId}" /></small></td>
						<td><c:out value="${m.themeName}" /></td>
						<td><c:out value="${m.title}" /></td>
						<td><c:out value="${m.text}" /></td>
						<td><c:out value="${m.create}" /></td>
						<td><c:choose>
								<c:when test="${m.deleted}">
									<span class="badge badge-del">削除済み</span>
								</c:when>
								<c:when test="${m.approved}">
									<span class="badge">公開中</span>
								</c:when>
								<c:otherwise>
									<span class="badge badge-wait">承認待ち</span>
								</c:otherwise>
							</c:choose></td>
						<td><c:if test="${not m.deleted}">
								<form class="inline-form" action="${ctx}/Admin/Mutters"
									method="post">
									<input type="hidden" name="id" value="${m.id}">
									<c:choose>
										<c:when test="${m.approved}">
											<input type="hidden" name="action" value="unapprove">
											<input type="submit" class="btn-small" value="承認取消">
										</c:when>
										<c:otherwise>
											<input type="hidden" name="action" value="approve">
											<input type="submit" class="btn-small" value="承認">
										</c:otherwise>
									</c:choose>
								</form>
							</c:if>
							<details>
								<summary>修正</summary>
								<form action="${ctx}/Admin/Mutters" method="post">
									<input type="hidden" name="action" value="update"> <input
										type="hidden" name="id" value="${m.id}">
									<div class="form-row">
										<label>件名</label> <input type="text" name="title"
											maxlength="100" value="<c:out value="${m.title}" />">
									</div>
									<div class="form-row">
										<label>本文</label>
										<textarea name="text" rows="3"><c:out value="${m.text}" /></textarea>
									</div>
									<input type="submit" class="btn-small" value="更新">
								</form>
							</details> <c:choose>
								<c:when test="${m.deleted}">
									<form class="inline-form" action="${ctx}/Admin/Mutters"
										method="post">
										<input type="hidden" name="action" value="restore"> <input
											type="hidden" name="id" value="${m.id}"> <input
											type="submit" class="btn-small" value="復活">
									</form>
								</c:when>
								<c:otherwise>
									<form class="inline-form" action="${ctx}/Admin/Mutters"
										method="post" data-confirm="この投稿を削除しますか?">
										<input type="hidden" name="action" value="delete"> <input
											type="hidden" name="id" value="${m.id}"> <input
											type="submit" class="btn-small btn-danger" value="削除">
									</form>
								</c:otherwise>
							</c:choose></td>
					</tr>
				</c:forEach>
			</table>
		</div>
	</main>
</body>
</html>
