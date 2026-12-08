<?php include_once "./blog/wp-load.php";?>
<!DOCTYPE html>
<html lang="ja">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="with=device-with, initial-scale=1.0">
        <meta name="robots" content="nofollow, noindex">
        <title>世界に勝つための陸上教室|ホーム</title>
        <link rel="stylesheet" href="css/style.css">
        <style>
    /* Recent entry*/

    ul.recent-entry-list {
        padding: 10px 0 0;
        margin: 10px 0 0;
        list-style: none;
        border-top: 1px solid;
    }

    ul.recent-entry-list li {
        overflow: hidden;
        padding-bottom: 10px;
        margin-bottom: 10px;
        border-bottom: 1px solid;
    }

    ul.recent-entry-list img {
        width: 80px;
        height: auto;
        margin-left: 10px;
        float: right;
    }

    span.recent-entry-date {
        display: inline-block;
        font-size: 12px;
        background: #322311;
        color: #fff;
        padding: 2px 10px;
        margin-bottom: 5px;
    }

    span.recent-entry-title {
        display: block;
    }
    </style>
        
    </head>
    <body id="top">
        <header id="header">
            <div id="hero-index">
                <img src="img/person-running-solid-full.svg" alt="ロゴ">
                <h1><a href="index.html">世界に勝つための陸上教室</a></h1>

                <a class="sns" href="https://x.com/" target="_blank">
                    <img src="img/x-twitter-brands-solid-full.svg" alt="x"
                        width="60px"></a>
                <a class="sns" href="https://www.instagram.com/"
                    target="_blank">
                    <img src="img/instagram-brands-solid-full.svg"
                        alt="instagram" width="60px"></a>
            </div>

            <nav id="icon">
                <ul>
                    <li id="iconItem1"><a href="index.html">ホーム</a></li>
                    <li id="iconItem2"><a href="index.html#news">お知らせ</a></li>
                    <li id="iconItem3"><a href="coach.html">コーチ</a></li>
                    <li id="iconItem4"><a href="access.html">練習会場</a></li>
                    <li id="iconItem5"><a href="money.html">料金案内</a></li>
                    <li id="iconItem6"><a href="toi.html">お問い合わせ</a></li>
                    <li id="iconItem7"><a href="blog">ブログ</a></li>
                    <li id="iconItem8"><a href="mail/contact.php">お問い合わせ２</a></li>
                    
                </ul>
            </nav>

            <div class="toggle">
                <span></span><span></span><span></span>
            </div>

        </header>

        
        <section class="slide">
            <div class="image-box">
                <img id="main-image" src="img/istockphoto-1155484156-1024x1024.jpg">
            </div>
        <div class="toolbar">
            <div class="nav">
                <div id="prev"><img src="img/arrow-left.svg"></div>
                <div id="page"></div>
                <div id="next"><img src="img/arrow-right.svg"></div>
            </div>
        </div>
    </section>

        <main>
            <!-- ここから追加 -->
    
    <div class="panel-content">
        <div class="wrap">
            <h2 class="entry-title">新着情報</h2>
            <ul class="recent-entry-list">
                <?php
                    $args     = array('post_type' => 'post', 'posts_per_page' => 3);
                    $my_query = new WP_Query($args);
                while ($my_query->have_posts()): $my_query->the_post();?>
                <li>
                    <a href="<?php the_permalink();?>"><?php the_post_thumbnail('thumbnail');?><span
                            class="recent-entry-date"><?php the_time('Y.m.d');?></span><span
                            class="recent-entry-title"><?php the_title();?></span></a>
                </li>
                <?php endwhile;
                    wp_reset_postdata();?>
            </ul>
        </div>
    </div>

    <!-- ここまで追加 -->

            <p
                id="hot">近年、世界の陸上競技レベルは飛躍的に向上しています。男子100mでは9秒台後半の記録が当たり前となり、男子800mでは17歳の選手が1分42秒台を記録し、世界王者やオリンピックチャンピオンを破るなど、若い世代の活躍も目覚ましいものがあります。また、女子種目では世界選手権の参加標準記録の多くが日本記録を上回っており、男子種目においても世界との差は決して小さくありません。<br>
                私たちは、この現状を打破し、世界で戦い、世界で勝てる選手を育成することを目指しています。世界を経験したコーチや現役トップアスリートを招き、最先端の技術や考え方に直接触れる機会を提供します。<br>
                世界を身近に感じながら仲間と切磋琢磨し、より高いレベルを目指す環境を通して、未来の国際舞台で活躍する選手の育成をこの大阪から取り組んでいます。
            </p>

        <section id="sekai">
                <div class="center">
            <div>
                <img src="img/deean-contest-1227639_1920 (1).jpg" id="bigimg">
            </div>
            <ul class="bbb">
                    <li class="ccc"><img src="img/deean-contest-1227639_1920 (1).jpg" class="thumb" data-image="img/deean-contest-1227639_1920 (1).jpg"></li>
                    <li class="ccc"><img src="img/sevas-stadium-1819141.jpg" class="thumb" data-image="img/sevas-stadium-1819141.jpg"></li>
                    <li class="ccc"><img src="img/domeckopol-athletics-651180.jpg" class="thumb" data-image="img/domeckopol-athletics-651180.jpg"></li>
                    <li class="ccc"><img src="img/istockphoto-129179170-1024x1024.jpg" class="thumb" data-image="img/istockphoto-129179170-1024x1024.jpg"></li>
            </ul>
        </div>
    </section>

            <h2 id="news">お知らせ</h2>
            
            <ul id="maru">
                <li>〇月〇日はお休みです。</li>
                <li>〇月〇日は〇〇選手が来てくださり、指導していただけます。</li>
                <li>〇月〇日は試合があります。<br>
                    集合時間は<a
                        href="access.html">現地</a>に8時集合です。各自、水分・お弁当持参してください。<br>
                    ゼッケンは<a href="access.html"> 現地</a>にて配布します。</li>
                <li>〇月〇日は様々な中学校・高校で集まり合同練習会を行ないます。<br>
                    集合時間・場所は変わりません。</li>
            </ul>

            <div>
                <h2>練習について</h2>
                <table id="info">
                    <tr>
                        <th>練習会場</th>
                        <td>大阪府○○市○○町00-00-00<a href="access.html">地図</a></td>
                    </tr>
                    <tr>
                        <th>電話番号</th>
                        <td>000-0000-0000</td>
                    </tr>
                    <tr>
                        <th>集合時間</th>
                        <td>9:00</td>
                    </tr>
                    <tr>
                        <th>休養日</th>
                        <td>日曜日・月曜日・木曜日</td>
                    </tr>
                    <tr>
                        <th>その他連絡など</th>
                        <td>お電話もしくは<a
                                href="toi.html">お問い合わせ</a>よりご連絡ください。<br>(当日のお休みや遅刻などの連絡は至急お電話ください。)</td>
                    </tr>
                </table>
            </div>

            <div>
                <h2>練習時間と内容</h2>
                <table id="time">
                    <tr>
                        <th>時間</th>
                        <td>練習内容</td>
                    </tr>
                    <tr>
                        <th>9:00～10:00</th>
                        <td>集合・点呼・ウォーミングアップ</td>
                    </tr>
                    <tr>
                        <th>10:00～10:30</th>
                        <td>全体ドリル練習</td>
                    </tr>
                    <tr>
                        <th>10:30～12:00</th>
                        <td>各自パート練習</td>
                    </tr>
                    <tr>
                        <th>12:00～12:45</th>
                        <td>昼食</td>
                    </tr>
                    <tr>
                        <th>12:45～15:00</th>
                        <td>各自パート練習</td>
                    </tr>
                    <tr>
                        <th>15:00～15:30</th>
                        <td>クールダウン・体操・解散</td>
                    </tr>
                </table>
            </div>

            <p id="rest">休憩はタイミングを見て入れます。<br>
                水分補給は各自個人の判断とってもらって構いません。<br>
                夏場はこちらでも水分や塩飴を用意しますがそれでも足らなくなってしまうことがあるので各自十分に水分など持参してきてください。それでも熱中症でたおれてしまう可能性があるので体調が悪ければ気軽にお申し上げ下さい。</p>

        </main>
        <a href="toi.html" class="entry-btn">入部・体験入部はこちら</a>
        <footer>
            <div class="gotop">
                <a href="#top"><img src="img/gotop.svg" alt="ページトップへ戻る"></a>
            </div>

            <div class="copyright">
                <a class="sns" href="https://x.com/" target="_blank">
                    <img src="img/x-twitter-brands-solid-full.svg" alt="x"
                        width="60px"></a>
                <a class="sns" href="https://www.instagram.com/"
                    target="_blank">
                    <img src="img/instagram-brands-solid-full.svg"
                        alt="instagram" width="60px"></a>

                <p>大阪府○○市○○町00-00-00</p><br>
                <p>000-0000-0000</p><br>
                <p class="copy-words">&copy;大阪から世界へ</p>
            </div>
        </footer>
        
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.1.0/jquery.min.js"></script>
<script src="Javascript/slick.min.js"></script>
<script src="Javascript/script.js"></script>


    </body>
</html>