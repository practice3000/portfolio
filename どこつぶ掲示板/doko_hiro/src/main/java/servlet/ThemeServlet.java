package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.ThemeDAO;
import model.User;

@WebServlet("/Theme")
//ThemeServletという設計図を作る(受付係)
//ブラウザ(テーマを見せて)→ThemeServlet(テーマを集めて)→ThemeDAO(DBの孫、Themeを集めてリスト化する)→theme.jsp(リストをお部屋に渡して画面に出す)
public class ThemeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String JSP = "/WEB-INF/jsp/theme.jsp";

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		User loginUser = (User) request.getSession().getAttribute("loginUser");
		if (loginUser == null) {
			response.sendRedirect("Login");
			return;
		}
		request.setAttribute("themeList", new ThemeDAO().findAll());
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
		//書かれた文字を受け取って綺麗にする。trim
		//nameはテーマの名前でdescriptionはその説明
		String name = request.getParameter("name");
		String description = request.getParameter("description");
		name = name == null ? "" : name.trim();
		description = description == null ? "" : description.trim();
		//ThemeDAOはDBの名簿をチェックしにいく
		ThemeDAO dao = new ThemeDAO();
		String error = null;
		if (name.isEmpty()) {
			error = "テーマ名を入力してください。";
		} else if (name.length() > 50 || description.length() > 200) {
			error = "テーマ名は50文字、説明は200文字までです。";
			//DBに同じ内容があるか
		} else if (dao.existsByName(name)) {
			error = "同じ名前のテーマが既にあります。";
		}

		if (error != null) {
			request.setAttribute("errorMsg", error);
			//findAllはDBの内容を全部持ってくる
			request.setAttribute("themeList", dao.findAll());
			request.getRequestDispatcher(JSP).forward(request, response);
			return;
		}
		//createはDBに新しく内容をいれる
		dao.create(name, description);
		//sendRedirectは同じ内容、二重登録を防ぐ。もう一度Themeのページに入り直す
		response.sendRedirect("Theme");
	}
}