<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!-- 
このDBを実行するとまずindex.jspが表示されそこからlogin.jsp(ログイン画面)→loginResultjsp(ログイン成功でどこつぶ一覧へ)→theme.jsp(テーマ選択)→main.jsp(掲示板画面へ)
それぞれ.javaで正しく入力されているか判断している
-->
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>どこつぶ ログイン</title>
<link rel="stylesheet" href="<c:url value='/css/style.css' />">
</head>
<body>
	<h1>どこつぶへようこそ</h1>
	<%-- c:ifは条件が合うときに表示　 --%>
	<c:if test="${not empty errorMsg}">

		<!-- c:outは中身を安全に出す。valueの中身を表示する。 -->
		<p style="color: red;">
			<c:out value="${errorMsg}" />
		</p>
	</c:if>
	<form action="Login" method="post">
		ユーザーID：<input type="text" name="id" value="<c:out value="${id}" />"><br>
		パスワード：<input type="text" name="pass"><br> <input
			type="submit" value="ログイン">
	</form>
	<p>
		<a href="NewUser">新規登録はこちら</a>
	</p>
</body>
</html>

