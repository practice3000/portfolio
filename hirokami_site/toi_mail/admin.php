<?php

session_start();

if (!isset($_SESSION['admin_logged_in']) || $_SESSION['admin_logged_in'] !== true) {

    header('Location: login.php');
    exit;

}


// DB接続
$dsn = 'mysql:host=localhost;dbname=form;charset=utf8mb4';
$db_user = 'hirokami_form';
$db_password = 'form0116';

try {

    $pdo = new PDO(
        $dsn,
        $db_user,
        $db_password,
        [
            PDO::ATTR_ERRMODE => PDO::ERRMODE_EXCEPTION,
            PDO::ATTR_DEFAULT_FETCH_MODE => PDO::FETCH_ASSOC
        ]
    );

} catch (PDOException $e) {

    exit('DB接続に失敗しました。');

}


// お問い合わせ一覧を取得
$sql = "SELECT * FROM toi_contact ORDER BY id DESC";

$stmt = $pdo->query($sql);

$contacts = $stmt->fetchAll();

?>

<!DOCTYPE html>
<html lang="ja">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>お問い合わせ管理</title>

    <style>

        body {
            font-family: sans-serif;
            margin: 30px;
        }

        h1 {
            margin-bottom: 20px;
        }

        .logout {
            margin-bottom: 20px;
        }

        table {
            border-collapse: collapse;
            width: 100%;
        }

        th,
        td {
            border: 1px solid #ccc;
            padding: 10px;
            vertical-align: top;
        }

        th {
            background: #f2f2f2;
        }

        .message {
            white-space: pre-wrap;
        }

    </style>

</head>

<body>

<h1>お問い合わせ管理</h1>

<p class="logout">
    <a href="logout.php">ログアウト</a>
</p>

<table>

    <thead>

        <tr>
            <th>ID</th>
            <th>お問い合わせ種類</th>
            <th>名前</th>
            <th>陸上経験</th>
            <th>専門種目</th>
            <th>知ったきっかけ</th>
            <th>お問い合わせの件</th>
            <th>お問い合わせ内容</th>
        </tr>

    </thead>

    <tbody>

        <?php foreach ($contacts as $contact): ?>

            <tr>

                <td>
                    <?= htmlspecialchars($contact['id'], ENT_QUOTES, 'UTF-8') ?>
                </td>

                <td>
                    <?= htmlspecialchars($contact['kind'], ENT_QUOTES, 'UTF-8') ?>
                </td>

                <td>
                    <?= htmlspecialchars($contact['name'], ENT_QUOTES, 'UTF-8') ?>
                </td>

                <td>
                    <?= htmlspecialchars($contact['first'], ENT_QUOTES, 'UTF-8') ?>
                </td>

                <td>
                    <?= htmlspecialchars($contact['track'], ENT_QUOTES, 'UTF-8') ?>
                </td>

                <td>
                    <?= htmlspecialchars($contact['know'], ENT_QUOTES, 'UTF-8') ?>
                </td>

                <td>
                    <?= htmlspecialchars($contact['subject'], ENT_QUOTES, 'UTF-8') ?>
                </td>

                <td class="message">
                    <?= htmlspecialchars($contact['message'], ENT_QUOTES, 'UTF-8') ?>
                </td>

            </tr>

        <?php endforeach; ?>

    </tbody>

</table>

</body>

</html>
