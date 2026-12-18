<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>どこつぶ 新規登録</title>
<link rel="stylesheet" href="<c:url value='/css/style.css' />">
</head>
<body>
	<div class="auth-box">
		<h1>新規登録</h1>
		<p class="lead">ユーザーIDと名前とパスワードを決めてください。</p>

		<c:if test="${not empty errorMsg}">
			<p class="error">
				<c:out value="${errorMsg}" />
			</p>
		</c:if>

		<div class="card">
			<form action="NewUser" method="post">
				<div class="form-row">
					<label for="id">ユーザーID</label> <input type="text" id="id"
						name="id" value="<c:out value="${id}" />">
				</div>
				<div class="form-row">
					<label for="name">名前</label> <input type="text" id="name"
						name="name" value="<c:out value="${name}" />">
				</div>
				<div class="form-row">
					<label for="pass">パスワード</label> <input type="password" id="pass"
						name="pass">
				</div>
				<input type="submit" class="btn-block" value="登録">
			</form>
		</div>

		<p class="sub-link">
			<a href="Login">ログイン画面に戻る</a>
		</p>
	</div>
</body>
</html>
