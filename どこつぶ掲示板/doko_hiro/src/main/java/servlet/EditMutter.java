package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import dao.MutterDAO;
import model.User;

@WebServlet("/EditMutter")
public class EditMutter extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");

		HttpSession session = request.getSession(false);
		User loginUser = session == null ? null : (User) session.getAttribute("loginUser");
		if (loginUser == null) {
			response.sendRedirect("Login");
			return;
		}

		try {
			int id = Integer.parseInt(request.getParameter("id"));
			String title = request.getParameter("title");
			String text = request.getParameter("text");
			if (title != null)
				title = title.trim();
			if (text != null)
				text = text.trim();

			if (text != null && !text.isEmpty()) {
				new MutterDAO().update(id, loginUser.getId(), title, text);
			}
		} catch (NumberFormatException e) {
			// 不正なidは無視して一覧に戻る
		}
		String theme = request.getParameter("theme");
		response.sendRedirect("Main" + (theme != null && theme.matches("\\d+") ? "?theme=" + theme : ""));
	}
}