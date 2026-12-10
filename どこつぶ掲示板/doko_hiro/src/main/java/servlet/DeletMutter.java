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

@WebServlet("/DeleteMutter")
public class DeletMutter extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		User loginUser = session == null ? null : (User) session.getAttribute("loginUser");
		if (loginUser == null) {
			response.sendRedirect("Login");
			return;
		}

		try {
			int id = Integer.parseInt(request.getParameter("id"));
			new MutterDAO().delete(id, loginUser.getId());
		} catch (NumberFormatException e) {
			// 不正なidは無視
		}
		String theme = request.getParameter("theme");
		response.sendRedirect("Main" + (theme != null && theme.matches("\\d+") ? "?theme=" + theme : ""));
	}
}