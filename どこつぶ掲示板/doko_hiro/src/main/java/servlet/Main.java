package servlet;

import java.io.IOException;

//import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.CommentDAO;
import dao.MutterDAO;
import dao.ThemeDAO;
import model.Mutter;
import model.PostMutterLogic;
import model.Theme;
import model.User;

@WebServlet("/Main")
public class Main extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String JSP = "/WEB-INF/jsp/main.jsp";

	//Themeのコンストラクを使う
	private Theme getTheme(HttpServletRequest request) {
		//tryとcatchはもしもの準備
		//テーマ一覧で上から1番目、2番目...と数えられ、テーマのリンクを踏むとURLがTheme=〇番目と表示される。そのcode
		try {
			//Interger.parseInt()は文字を数字に変換する
			int id = Integer.parseInt(request.getParameter("theme"));
			return new ThemeDAO().findById(id);
		} catch (NumberFormatException e) {
			return null;
		}
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		User loginUser = (User) request.getSession().getAttribute("loginUser");
		if (loginUser == null) {
			response.sendRedirect("Login");
			return;
		}
		Theme theme = getTheme(request);
		if (theme == null) {
			response.sendRedirect("Theme");
			return;
		}
		//テーマを選ぶ？
		request.setAttribute("theme", theme);
		request.setAttribute("mutterList", new MutterDAO().findAll(loginUser.getId(), theme.getId()));
		//つぶやいたものにコメントする
		request.setAttribute("commentMap", new CommentDAO().findByTheme(theme.getId()));
		request.getRequestDispatcher(JSP).forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");

		User loginUser = (User) request.getSession().getAttribute("loginUser");
		if (loginUser == null) {
			response.sendRedirect("Login");
			return;
		}

		// どのテーマに書くのか、フォームのかくし番号から調べる
		Theme theme = getTheme(request);
		if (theme == null) {
			response.sendRedirect("Theme");
			return;
		}

		String title = request.getParameter("title");
		String text = request.getParameter("text");
		title = title == null ? "" : title.trim();

		if (text != null && text.trim().length() != 0) {
			Mutter mutter = new Mutter(loginUser.getId(), loginUser.getName(), title, text.trim());
			mutter.setThemeId(theme.getId()); // ← 番号のシールを貼る
			new PostMutterLogic().execute(mutter);

			response.sendRedirect("Main?theme=" + theme.getId()); // ← 同じテーマの掲示板に戻る
			return;
		}

		// 入力エラー
		request.setAttribute("errorMsg", "※つぶやきを入力してください");
		request.setAttribute("theme", theme);
		request.setAttribute("mutterList", new MutterDAO().findAll(loginUser.getId(), theme.getId()));
		//つぶやきにコメント
		request.setAttribute("commentMap", new CommentDAO().findByTheme(theme.getId()));
		request.getRequestDispatcher(JSP).forward(request, response);
	}
}
