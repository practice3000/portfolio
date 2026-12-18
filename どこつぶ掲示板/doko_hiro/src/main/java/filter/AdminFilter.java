package filter;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import model.User;

@WebFilter(urlPatterns = { "/Admin", "/Admin/*" })
public class AdminFilter implements Filter {

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse res = (HttpServletResponse) response;

		HttpSession session = req.getSession(false);
		User loginUser = session == null ? null : (User) session.getAttribute("loginUser");

		if (loginUser == null) {
			res.sendRedirect(req.getContextPath() + "/Login");
			return;
		}
		if (!loginUser.isAdmin()) {
			res.sendError(HttpServletResponse.SC_FORBIDDEN); // 403:管理者以外は入れない
			return;
		}
		chain.doFilter(request, response);
	}
}
