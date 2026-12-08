<?php

// フォームからデータを受け取る
$tel = $_POST['tel'] ?? '';
$email = $_POST['email'] ?? '';
$title = $_POST['title'] ?? '';
$message = $_POST['message'] ?? '';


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
$sql = "INSERT INTO form_contact
        (tel, email, title, message)
        VALUES
        (:tel, :email, :title, :message)";

$stmt = $pdo->prepare($sql);

$stmt->execute([
    ':tel' => $tel,
    ':email' => $email,
    ':title' => $title,
    ':message' => $message
]);


// 管理者のメールアドレス
$admin_email = 'lianlianxi271@gmail.com';


// 管理者へのメール
$admin_message = "
お問い合わせがありました。

電話番号：{$tel}
メールアドレス：{$email}

お問い合わせの件：
{$title}

お問い合わせ内容：
{$message}
";

mb_send_mail(
    $admin_email,
    'お問い合わせがありました',
    $admin_message,
    "From: {$admin_email}"
);


// 入力者への確認メール
$user_message = "
お問い合わせありがとうございます。

以下の内容で受け付けました。

電話番号：{$tel}

お問い合わせの件：
{$title}

お問い合わせ内容：
{$message}

担当者より改めてご連絡いたします。
";

mb_send_mail(
    $email,
    'お問い合わせありがとうございます',
    $user_message,
    "From: {$admin_email}"
);


// Thanksページへ
header('Location: ../thankyou.php');
exit;

?>
