<?php
session_start();

$error = '';

if ($_SERVER['REQUEST_METHOD'] === 'POST') {

    $password = $_POST['password'] ?? '';

    // 管理画面のパスワード
    // password_hash()で作成したハッシュを入れる
    $password_hash = '$2y$10$ここにハッシュを入れる';

    if (password_verify($password, $password_hash)) {

        $_SESSION['admin_logged_in'] = true;

        header('Location: admin.php');
        exit;

    } else {

        $error = 'パスワードが違います。';

    }
}
?>

<!DOCTYPE html>
<html lang="ja">
<head>
    <meta charset="UTF-8">
    <title>管理者ログイン</title>
</head>

<body>

<h1>管理者ログイン</h1>

<?php if ($error): ?>
    <p style="color:red;">
        <?= htmlspecialchars($error, ENT_QUOTES, 'UTF-8') ?>
    </p>
<?php endif; ?>

<form method="post">

    <p>
        <label>
            パスワード
            <input type="password" name="password" required>
        </label>
    </p>

    <button type="submit">ログイン</button>

</form>

</body>
</html>
