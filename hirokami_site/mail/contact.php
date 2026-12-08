<!DOCTYPE html>
<html lang="ja">

<head>
    <meta charset="UTF-8">
    <title>お問い合わせ</title>
</head>

<body>
    

<h1>お問い合わせ</h1>

<form id="contactform" action="sendmail/sendmail.php" method="post">

    <p>
        <label for="tel">電話番号</label><br>
        <input type="tel" id="tel" name="tel" required>
    </p>

    <p>
        <label for="email">メールアドレス</label><br>
        <input type="email" id="email" name="email" required>
    </p>

    <p>
        <label for="title">お問い合わせの件</label><br>
        <input type="text" id="title" name="title" placeholder="タイトル" required>
    </p>

    <p>
        <label for="message">お問い合わせの具体的な内容</label><br>
        <textarea id="message" name="message" required></textarea>
    </p>

    <p>
        <input type="submit" value="送信する">
    </p>

</form>


</body>
</html>
