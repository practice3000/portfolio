package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.CommentDAO;
import model.User;

@WebServlet("/DeleteComment")
public class DeleteComment extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		User loginUser = (User) request.getSession().getAttribute("loginUser");
		if (loginUser == null) {
			response.sendRedirect("Login");
			return;
		}

		try {
			int id = Integer.parseInt(request.getParameter("id"));
			new CommentDAO().delete(id, loginUser.getId(), loginUser.isAdmin());
		} catch (NumberFormatException e) {
			// 不正なidは無視して戻る
		}

		String theme = request.getParameter("theme");
		response.sendRedirect(theme != null && theme.matches("\\d+") ? "Main?theme=" + theme : "Theme");
	}
}
