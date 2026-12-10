package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.UserDAO;
import model.User;

@WebServlet("/Admin/Users")
public class AdminUsers extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setAttribute("userList", new UserDAO().findAll());
		request.getRequestDispatcher("/WEB-INF/jsp/adminUsers.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");

		User loginUser = (User) request.getSession().getAttribute("loginUser");
		String action = request.getParameter("action");
		String id = request.getParameter("id");
		UserDAO dao = new UserDAO();

		if (id != null && action != null) {
			boolean isSelf = loginUser.getId().equals(id);

			switch (action) {
			case "update":
				String name = request.getParameter("name");
				String role = request.getParameter("role");
				String pass = request.getParameter("pass");
				if (name != null)
					name = name.trim();

				// 自分の権限は変えられない(管理者がいなくなるのを防ぐ)
				if (isSelf || !"ADMIN".equals(role)) {
					role = isSelf ? "ADMIN" : "USER";
				}
				if (name != null && !name.isEmpty()) {
					String newPass = (pass == null || pass.isEmpty()) ? null : pass;
					dao.updateByAdmin(id, name, role, newPass);
				}
				break;
			case "delete":
				if (!isSelf) { // 自分自身は削除できない
					dao.setDeleted(id, true);
				}
				break;
			case "restore":
				dao.setDeleted(id, false);
				break;
			default:
				break;
			}
		}
		response.sendRedirect(request.getContextPath() + "/Admin/Users");
	}
}
