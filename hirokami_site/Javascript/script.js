'use strict'

//スライドショー
const images = ['img/istockphoto-1155484156-1024x1024.jpg',
    'img/istockphoto-1401889590-1024x1024.jpg',
    'img/istockphoto-1174864719-1024x1024.jpg',
    'img/e_stamm-track-and-field-5981702_1920.jpg',
    'img/istockphoto-147875257-1024x1024.jpg',
];

let current = 0;

function changeImage(num) {
    if (current + num < 0) {
        current = images.length -1;
    } else if (current + num >= images.length) {
        current = 0;
    }else{
    current += num;
    }
    document.getElementById('main-image').src = images[current];
    pageNum();
}

function pageNum() {
    document.getElementById('page').textContent = `${current + 1}/${images.length}`;
}

pageNum();

document.getElementById('prev').onclick = function () {
    changeImage(-1);
};
document.getElementById('next').onclick = function () {
    changeImage(1);
};

function changeImage2() {
    if (current + 1 >= images.length) {
        current = 0;
    } else {
        current += 1;
    }

    document.getElementById('main-image').src = images[current];
    pageNum();
}

//setInterval(changeImage2, 3000);

//refresh();

//お問い合わせフォーム
/*
const form = document.querySelector("form-main");
const nameInput = document.querySelector("#name");


form.addEventListener("submit", function (e) {

    // 前回のエラーメッセージを削除
    const error = document.querySelector(".error");
    if (error) {
        error.remove();
    }

    // 枠線を元に戻す
    nameInput.style.border = "";

    // 名前が未入力なら
    if (nameInput.value.trim() === "") {
        e.preventDefault();

        nameInput.style.border = "1px solid red";

        nameInput.insertAdjacentHTML(
            "afterend",
            '<span class="error" style="color:red;"> お名前を入力してください</span>'
        );
    }
});
*/


// sekai画像切り替え
const thumbs = document.querySelectorAll('.thumb');
thumbs.forEach(function (item, index) {
    item.onclick = function () {
        document.getElementById('bigimg').src = this.dataset.image;
    }
});

//nav（ハンバーガーはスマホ幅のときだけ使う）
$(function () {
    const mobileMedia = window.matchMedia('(max-width: 768px)');

    function closeMenu() {
        $('.toggle').removeClass('active');
        $('#icon').removeClass('active');
    }

    $('.toggle').click(function () {
        if (!mobileMedia.matches) {
            return;
        }
        $(this).toggleClass('active');
        $('#icon').toggleClass('active', $(this).hasClass('active'));
    });

    // メニューのリンクを押したら閉じる
    $('#icon a').click(function () {
        if (mobileMedia.matches) {
            closeMenu();
        }
    });

    // PCの幅になったら閉じる
    mobileMedia.addEventListener('change', function (e) {
        if (!e.matches) {
            closeMenu();
        }
    });
});

//コーチ紹介
$(function () {
    $('.coach-list').slick({
        slidesToShow: 3,      // 一度に3人表示
        slidesToScroll: 1,    // 1人ずつスライド
        infinite: true,       // 無限ループ
        arrows: true,         // ← →
        dots: true,           // 下のドット
        //autoplay: false,      // 自動再生しない
        speed: 500,           // スライド速度
        responsive: [
            {
                breakpoint: 768,
                settings: {
                    slidesToShow: 1
                }
            }
        ]
    });
});