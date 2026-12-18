<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%--
このDBを実行するとまずindex.jspが表示されそこからlogin.jsp(ログイン画面)→loginResultjsp(ログイン成功でどこつぶ一覧へ)→theme.jsp(テーマ選択)→main.jsp(掲示板画面へ)
それぞれ.javaで正しく入力されているか判断している
--%>
<!DOCTYPE html>
<html lang="ja">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>どこつぶ ログイン</title>
<link rel="stylesheet" href="<c:url value='/css/style.css' />">
</head>
<body>
	<div class="auth-box">
		<h1>どこつぶ</h1>
		<p class="lead">ログインしてはじめましょう</p>

		<%-- c:ifは条件が合うときに表示 --%>
		<c:if test="${not empty errorMsg}">
			<%-- c:outは中身を安全に出す。valueの中身を表示する。 --%>
			<p class="error">
				<c:out value="${errorMsg}" />
			</p>
		</c:if>

		<div class="card">
			<form action="Login" method="post">
				<div class="form-row">
					<label for="id">ユーザーID</label> <input type="text" id="id"
						name="id" value="<c:out value="${id}" />">
				</div>
				<div class="form-row">
					<label for="pass">パスワード</label> <input type="password" id="pass"
						name="pass">
				</div>
				<input type="submit" class="btn-block" value="ログイン">
			</form>
		</div>

		<p class="sub-link">
			<a href="NewUser">新規登録はこちら</a>
		</p>
	</div>
</body>
</html>
