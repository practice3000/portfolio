<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>ユーザー管理</title>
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
		<h1>ユーザー管理</h1>
		<p class="nav-row">
			<a href="${ctx}/Admin">管理画面に戻る</a>
		</p>

		<div class="table-wrap">
			<table class="admin-table">
				<tr>
					<th>ID</th>
					<th>名前</th>
					<th>権限</th>
					<th>状態</th>
					<th>操作</th>
				</tr>
				<c:forEach var="u" items="${userList}">
					<tr>
						<td><c:out value="${u.id}" /></td>
						<td><c:out value="${u.name}" /></td>
						<td>${u.role}</td>
						<td><c:choose>
								<c:when test="${u.deleted}">
									<span class="badge badge-del">削除済み</span>
								</c:when>
								<c:otherwise>有効</c:otherwise>
							</c:choose></td>
						<td><details>
								<summary>修正</summary>
								<form action="${ctx}/Admin/Users" method="post">
									<input type="hidden" name="action" value="update"> <input
										type="hidden" name="id" value="${u.id}">
									<div class="form-row">
										<label>名前</label> <input type="text" name="name"
											value="<c:out value="${u.name}" />">
									</div>
									<div class="form-row">
										<label>権限</label> <select name="role">
											<option value="USER" ${u.role == 'USER' ? 'selected' : ''}>USER</option>
											<option value="ADMIN" ${u.role == 'ADMIN' ? 'selected' : ''}>ADMIN</option>
										</select>
									</div>
									<div class="form-row">
										<label>新しいパスワード(変えるときだけ)</label> <input type="password"
											name="pass">
									</div>
									<input type="submit" class="btn-small" value="更新">
								</form>
							</details> <c:choose>
								<c:when test="${u.deleted}">
									<form class="inline-form" action="${ctx}/Admin/Users"
										method="post">
										<input type="hidden" name="action" value="restore"> <input
											type="hidden" name="id" value="${u.id}"> <input
											type="submit" class="btn-small" value="復活">
									</form>
								</c:when>
								<c:when test="${u.id != loginUser.id}">
									<form class="inline-form" action="${ctx}/Admin/Users"
										method="post"
										data-confirm="このユーザーを削除しますか?">
										<input type="hidden" name="action" value="delete"> <input
											type="hidden" name="id" value="${u.id}"> <input
											type="submit" class="btn-small btn-danger" value="削除">
									</form>
								</c:when>
							</c:choose></td>
					</tr>
				</c:forEach>
			</table>
		</div>
	</main>
</body>
</html>
