<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>どこつぶ 新規登録</title>
<link rel="stylesheet" href="<c:url value='/css/style.css' />">
</head>
<body>
  <h1>新規登録</h1>
  <c:if test="${not empty errorMsg}">
    <p style="color:red;"><c:out value="${errorMsg}" /></p>
  </c:if>
  <form action="NewUser" method="post">
    ユーザーID：<input type="text" name="id" value="<c:out value="${id}" />"><br>
    名前：<input type="text" name="name" value="<c:out value="${name}" />"><br>
    パスワード：<input type="password" name="pass"><br>
    <input type="submit" value="登録">
  </form>
  <p><a href="Login">ログイン画面に戻る</a></p>
</body>
</html>