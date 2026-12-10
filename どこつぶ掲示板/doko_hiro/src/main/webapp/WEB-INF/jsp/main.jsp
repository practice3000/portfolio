<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>どこつぶメイン</title>
<style>
p {
	margin: 5px 0;
}

small {
	font-size: 0.8em;
	color: gray;
}

.like-btn {
	cursor: pointer;
	background: none;
	border: 1px solid #ccc;
	border-radius: 16px;
	padding: 2px 10px;
}

.like-btn .heart {
	color: #999;
}

.like-btn.liked .heart {
	color: red;
}

.like-btn.liked {
	border-color: red;
}
</style>
<link rel="stylesheet" href="<c:url value='/css/style.css' />">
</head>
<body>
	<h1>
		<c:out value="${theme.name}" />
	</h1>
	<p>
		<c:out value="${theme.description}" />
	</p>
	<a href="Theme">テーマ一覧に戻る</a>
	<p>
		ようこそ、${loginUser.name}さん
		<c:if test="${loginUser.admin}">
			<a href="Admin">管理画面</a>
		</c:if>
	</p>
	<a href="Logout">ログアウト</a>
	<a href="Main">更新</a>
	<br>
	<form action="Main" method="post">
		<input type="hidden" name="theme" value="${theme.id}"> <label
			for="title">件名</label> <input type="text" id="title" name="title"
			maxlength="100"><br> <label for="text">つぶやき:</label> <input
			type="text" id="text" name="text"> <input type="submit"
			value="投稿">
	</form>
	<!-- リクエストスコープにエラーメッセージがある場合は表示 -->
	<c:if test="${not empty errorMsg}">
		<p style="color: red;">
			<c:out value="${errorMsg}" />
		</p>
	</c:if>

	<a href="Main?theme=${theme.id}">更新</a>

	<p>つぶやき一覧</p>
	<c:forEach var="mutter" items="${mutterList}" varStatus="status">
		<div>
			<p>
				${status.index + 1}.
				<c:if test="${not empty mutter.title}">
					<strong><c:out value="${mutter.title}" /></strong>
				</c:if>
				[
				<c:out value="${mutter.userName}" />
				] /
				<c:out value="${mutter.text}" />
				<small>(<c:out value="${mutter.create}" />)
				</small>
			</p>

			<!-- いいねボタン(押すと非同期で更新) -->
			<button type="button"
				class="like-btn ${mutter.likeMe ? 'liked' : ''}"
				data-id="${mutter.id}">
				<span class="heart">${mutter.likeMe ? '♥' : '♡'}</span> <span
					class="count">${mutter.likeCount}</span>
			</button>

			<!-- 自分の投稿だけ修正・削除を表示 -->
			<c:if test="${mutter.userId == loginUser.id}">
				<details>
					<summary>修正</summary>
					<form action="EditMutter" method="post">
						<input type="hidden" name="id" value="${mutter.id}"> 件名:<input
							type="text" name="title"
							value="<c:out value="${mutter.title}" />"><br>
						<textarea name="text" rows="3" cols="40"><c:out
								value="${mutter.text}" /></textarea>
						<br> <input type="submit" value="更新"> <input
							type="hidden" name="theme" value="${theme.id}">
					</form>
				</details>
				<form action="DeleteMutter" method="post"
					onsubmit="return confirm('削除しますか?');">
					<input type="hidden" name="id" value="${mutter.id}"> <input
						type="submit" value="削除"> <input type="hidden"
						name="theme" value="${theme.id}">
				</form>
			</c:if>
			<!-- コメント -->
			<c:set var="comments" value="${commentMap[mutter.id]}" />
			<div style="margin-left: 2em;">
				<details ${not empty comments ? 'open' : ''}>
					<summary>コメント(${empty comments ? 0 : comments.size()})</summary>

					<c:forEach var="cm" items="${comments}">
						<p>
							<c:out value="${cm.userName}" />
							:
							<c:out value="${cm.text}" />
							<small>(<c:out value="${cm.create}" />)
							</small>
							<c:if test="${cm.userId == loginUser.id || loginUser.admin}">
								<form action="DeleteComment" method="post"
									style="display: inline;"
									onsubmit="return confirm('コメントを削除しますか?');">
									<input type="hidden" name="theme" value="${theme.id}">
									<input type="hidden" name="id" value="${cm.id}"> <input
										type="submit" value="削除">
								</form>
							</c:if>
						</p>
					</c:forEach>

					<form action="AddComment" method="post">
						<input type="hidden" name="theme" value="${theme.id}"> <input
							type="hidden" name="mutterId" value="${mutter.id}"> <input
							type="text" name="text" maxlength="500" size="40"
							placeholder="コメントを書く"> <input type="submit" value="コメント">
					</form>
				</details>
			</div>
			<hr>
		</div>
	</c:forEach>

	<script>
	document.querySelectorAll('.like-btn').forEach(function (btn) {
	  btn.addEventListener('click', async function () {
	    try {
	      const res = await fetch('Like', {
	        method: 'POST',
	        headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
	        body: 'id=' + encodeURIComponent(btn.dataset.id)
	      });
	      if (!res.ok) throw new Error(res.status);
	      const data = await res.json();
	      btn.classList.toggle('liked', data.liked);
	      btn.querySelector('.heart').textContent = data.liked ? '♥' : '♡';
	      btn.querySelector('.count').textContent = data.count;
	    } catch (e) {
	    	 alert('いいねに失敗しました(' + e.message + ')');
	    }
	  });
	});
	</script>

</body>
</html>