<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>ユーザー管理</title>
<link rel="stylesheet" href="<c:url value='/css/style.css' />">
</head>
<body>
	<h1>ユーザー管理</h1>
	<a href="${ctx}/Admin">管理画面に戻る</a>

	<table border="1" cellpadding="4">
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
				<td>${u.deleted ? '削除済み' : '有効'}</td>
				<td><details>
						<summary>修正</summary>
						<form action="${ctx}/Admin/Users" method="post">
							<input type="hidden" name="action" value="update"> <input
								type="hidden" name="id" value="${u.id}"> 名前:<input
								type="text" name="name" value="<c:out value="${u.name}" />"><br>
							権限:<select name="role">
								<option value="USER" ${u.role == 'USER' ? 'selected' : ''}>USER</option>
								<option value="ADMIN" ${u.role == 'ADMIN' ? 'selected' : ''}>ADMIN</option>
							</select><br> 新しいパスワード(変えるときだけ):<input type="password" name="pass"><br>
							<input type="submit" value="更新">
						</form>
					</details> <c:choose>
						<c:when test="${u.deleted}">
							<form action="${ctx}/Admin/Users" method="post">
								<input type="hidden" name="action" value="restore"> <input
									type="hidden" name="id" value="${u.id}"> <input
									type="submit" value="復活">
							</form>
						</c:when>
						<c:when test="${u.id != loginUser.id}">
							<form action="${ctx}/Admin/Users" method="post"
								onsubmit="return confirm('このユーザーを削除しますか?');">
								<input type="hidden" name="action" value="delete"> <input
									type="hidden" name="id" value="${u.id}"> <input
									type="submit" value="削除">
							</form>
						</c:when>
					</c:choose></td>
			</tr>
		</c:forEach>
	</table>
</body>
</html>