package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.CommentDAO;
import model.User;

@WebServlet("/AddComment")
public class AddComment extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");

		User loginUser = (User) request.getSession().getAttribute("loginUser");
		if (loginUser == null) {
			response.sendRedirect("Login");
			return;
		}

		try {
			int mutterId = Integer.parseInt(request.getParameter("mutterId"));
			String text = request.getParameter("text");
			text = text == null ? "" : text.trim();

			CommentDAO dao = new CommentDAO();
			if (!text.isEmpty() && text.length() <= 500 && dao.existsMutter(mutterId)) {
				dao.create(mutterId, loginUser.getId(), loginUser.getName(), text);
			}
		} catch (NumberFormatException e) {
			// 不正なidは無視して戻る
		}

		String theme = request.getParameter("theme");
		response.sendRedirect(theme != null && theme.matches("\\d+") ? "Main?theme=" + theme : "Theme"
				+ "");
	}
}