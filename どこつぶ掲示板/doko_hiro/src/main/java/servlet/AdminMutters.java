package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.MutterDAO;

@WebServlet("/Admin/Mutters")
public class AdminMutters extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setAttribute("mutterList", new MutterDAO().findAllForAdmin());
		request.getRequestDispatcher("/WEB-INF/jsp/adminMutters.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");

		String action = request.getParameter("action");
		MutterDAO dao = new MutterDAO();

		try {
			int id = Integer.parseInt(request.getParameter("id"));

			if (action != null) {
				switch (action) {
				case "update":
					String title = request.getParameter("title");
					String text = request.getParameter("text");
					if (title == null) title = "";
					title = title.trim();
					if (text != null && !text.trim().isEmpty()) {
						dao.updateByAdmin(id, title, text.trim());
					}
					break;
				case "delete":
					dao.setDeleted(id, true);
					break;
				case "restore":
					dao.setDeleted(id, false);
					break;
				case "approve":
					dao.setApproved(id, true);
					break;
				case "unapprove":
					dao.setApproved(id, false);
					break;
				default:
					break;
				}
			}
		} catch (NumberFormatException e) {
			// 不正なidは無視して一覧に戻る
		}
		response.sendRedirect(request.getContextPath() + "/Admin/Mutters");
	}
}
