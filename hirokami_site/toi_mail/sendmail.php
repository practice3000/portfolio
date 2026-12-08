<?php

// フォームからデータを受け取る
$kind = $_POST['kind'] ?? '';
$name = $_POST['name'] ?? '';
$first = $_POST['first'] ?? '';
$track = $_POST['track'] ?? [];
$know = $_POST['know'] ?? [];
$subject = $_POST['subject'] ?? '';
$message = $_POST['message'] ?? '';


// checkboxは配列なので、文字列に変換
$track = implode(', ', $track);
$know = implode(', ', $know);


// DB接続
$dsn = 'mysql:host=localhost;dbname=form;charset=utf8mb4';
$db_user = 'hirokami_form';
$db_password = 'form0116';


try {

    $pdo = new PDO($dsn, $db_user, $db_password);

    $pdo->setAttribute(PDO::ATTR_ERRMODE, PDO::ERRMODE_EXCEPTION);

} catch (PDOException $e) {

    exit('DB接続に失敗しました。');

}


// DBに保存
$sql = "INSERT INTO toi_contact
        (kind, name, first, track, know, subject, message)
        VALUES
        (:kind, :name, :first, :track, :know, :subject, :message)";

$stmt = $pdo->prepare($sql);

$stmt->execute([
    ':kind' => $kind,
    ':name' => $name,
    ':first' => $first,
    ':track' => $track,
    ':know' => $know,
    ':subject' => $subject,
    ':message' => $message
]);


// 管理者へメール
$admin_email = 'lianlianxi271@gmail.com';

$mail_message = "
お問い合わせがありました。

【お問い合わせの種類】
{$kind}

【お名前】
{$name}

【陸上経験】
{$first}

【専門種目】
{$track}

【このクラブを知ったきっかけ】
{$know}

【お問い合わせの件】
{$subject}

【お問い合わせ内容】
{$message}
";

$headers = "From: {$admin_email}";

mb_send_mail(
    $admin_email,
    'お問い合わせがありました',
    $mail_message,
    $headers
);


// Thanksページへ
header('Location:thanks.php');
exit;

?>
