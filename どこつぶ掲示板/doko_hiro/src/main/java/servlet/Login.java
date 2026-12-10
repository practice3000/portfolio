package servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import model.LoginLogic;
import model.User;

@WebServlet("/Login")
public class Login extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	//doGetはリンクをクリックしたりURLを開いたときに動く 
	// ログイン画面を表示（直接アクセス・新規登録後・ログアウト後はここに来る）
	protected void doGet(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		/*
		 フォワード
		 login.jspというファイルにお客様を案内する
		 requestはお客さんからの手紙でresponseはお客さんに返事する手紙
		 */
		request.getRequestDispatcher("/WEB-INF/jsp/login.jsp")
				.forward(request, response);
	}

	//doPostは送信ボタンを押したときに動く
	protected void doPost(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");
		//formで書かれたidとpassを受け取る
		String id = request.getParameter("id");
		String pass = request.getParameter("pass");
		//login.jspと同じ内容かチェック。trimは入力された空白を取り除く
		if (id != null)
			id = id.trim();

		// IDとパスワードをDBで本人かどうかチェックし、成功ならDBから取り出したUser、失敗ならnull
		LoginLogic loginLogic = new LoginLogic();
		User loginUser = loginLogic.execute(id, pass);
		//合っていた時(ログイン成功)=!nullは何かが帰ってきた、本人だったということ
		if (loginUser != null) {
			//セッションスコープはその人専用のロッカー、ブラウザを閉じると入力し直し
			HttpSession session = request.getSession();
			//setAttributeは名前を付けて預ける。
			//loginUserという変数に名前を付けてloginUserという物を預ける
			session.setAttribute("loginUser", loginUser);
			request.getRequestDispatcher("/WEB-INF/jsp/loginResult.jsp")
					.forward(request, response);
		} else {
			// 失敗：エラーメッセージを付けてログイン画面に戻す
			request.setAttribute("errorMsg", "IDまたはパスワードが違います。");
			request.setAttribute("id", id);
			RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/jsp/login.jsp");
			dispatcher.forward(request, response);
		}
	}
}
