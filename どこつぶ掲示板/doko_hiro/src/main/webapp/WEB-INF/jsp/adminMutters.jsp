<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>投稿管理</title>
<link rel="stylesheet" href="<c:url value='/css/style.css' />">
</head>
<body>
	<h1>投稿管理</h1>
	<a href="${ctx}/Admin">管理画面に戻る</a>
	<p>
		<small>承認待ちの投稿が上に表示されます。</small>
	</p>

	<table border="1" cellpadding="4">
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
				<td><c:out value="${m.userName}" /><br>
				<small><c:out value="${m.userId}" /></small></td>
				<td><c:out value="${m.themeName}" /></td>
				<td><c:out value="${m.title}" /></td>
				<td><c:out value="${m.text}" /></td>
				<td><c:out value="${m.create}" /></td>
				<td><c:choose>
						<c:when test="${m.deleted}">削除済み</c:when>
						<c:when test="${m.approved}">公開中</c:when>
						<c:otherwise>
							<strong>承認待ち</strong>
						</c:otherwise>
					</c:choose></td>
				<td><c:if test="${not m.deleted}">
						<c:choose>
							<c:when test="${m.approved}">
								<form action="${ctx}/Admin/Mutters" method="post">
									<input type="hidden" name="action" value="unapprove"> <input
										type="hidden" name="id" value="${m.id}"> <input
										type="submit" value="承認取消">
								</form>
							</c:when>
							<c:otherwise>
								<form action="${ctx}/Admin/Mutters" method="post">
									<input type="hidden" name="action" value="approve"> <input
										type="hidden" name="id" value="${m.id}"> <input
										type="submit" value="承認">
								</form>
							</c:otherwise>
						</c:choose>
					</c:if> <details>
						<summary>修正</summary>
						<form action="${ctx}/Admin/Mutters" method="post">
							<input type="hidden" name="action" value="update"> <input
								type="hidden" name="id" value="${m.id}"> 件名:<input
								type="text" name="title" maxlength="100"
								value="<c:out value="${m.title}" />"><br>
							<textarea name="text" rows="3" cols="40"><c:out
									value="${m.text}" /></textarea>
							<br> <input type="submit" value="更新">
						</form>
					</details> <c:choose>
						<c:when test="${m.deleted}">
							<form action="${ctx}/Admin/Mutters" method="post">
								<input type="hidden" name="action" value="restore"> <input
									type="hidden" name="id" value="${m.id}"> <input
									type="submit" value="復活">
							</form>
						</c:when>
						<c:otherwise>
							<form action="${ctx}/Admin/Mutters" method="post"
								onsubmit="return confirm('この投稿を削除しますか?');">
								<input type="hidden" name="action" value="delete"> <input
									type="hidden" name="id" value="${m.id}"> <input
									type="submit" value="削除">
							</form>
						</c:otherwise>
					</c:choose></td>
			</tr>
		</c:forEach>
	</table>
</body>
</html>