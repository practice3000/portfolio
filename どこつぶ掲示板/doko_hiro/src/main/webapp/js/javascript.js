/* 確認ダイアログ
   使い方: <form data-confirm="削除しますか?"> と書く
   「キャンセル」を押すと、送信を止める
    */
document.addEventListener('submit', function(e) {
    var message = e.target.dataset.confirm;
    if (message && !confirm(message)) {
        e.preventDefault();
    }
});

/* いいねボタン
   使い方: <button class="like-btn" data-id="つぶやきのID" data-url="…/Like">
   押すとサーバーに送って、ハートと数字だけを書きかえる(ページは動かない)
   */
document.addEventListener('click', async function(e) {
    var btn = e.target.closest('.like-btn');
    if (!btn || btn.disabled) {
        return;
    }

    btn.disabled = true; // 連打をふせぐ
    try {
        var res = await fetch(btn.dataset.url, {
            method: 'POST',
            headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
            body: 'id=' + encodeURIComponent(btn.dataset.id)
        });
        if (!res.ok) {
            throw new Error(res.status);
        }
        var data = await res.json();
        btn.classList.toggle('liked', data.liked);
        btn.querySelector('.heart').textContent = data.liked ? '♥' : '♡';
        btn.querySelector('.count').textContent = data.count;
    } catch (err) {
        alert('いいねに失敗しました(' + err.message + ')');
    } finally {
        btn.disabled = false;
    }
});
