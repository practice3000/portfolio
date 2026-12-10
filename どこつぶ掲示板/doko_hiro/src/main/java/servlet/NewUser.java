package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import dao.UserDAO;
import model.User;

@WebServlet("/NewUser")
public class NewUser extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String JSP = "/WEB-INF/jsp/newUser.jsp";

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher(JSP).forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String id = request.getParameter("id");
        String name = request.getParameter("name");
        String pass = request.getParameter("pass");
        if (id != null) id = id.trim();
        if (name != null) name = name.trim();

        // 入力チェック
        if (id == null || id.isEmpty() || name == null || name.isEmpty()
                || pass == null || pass.isEmpty()) {
            back(request, response, id, name, "すべての項目を入力してください。");
            return;
        }

        UserDAO dao = new UserDAO();

        // 重複チェック
        if (dao.findByUserId(id) != null) {
            back(request, response, id, name, "そのユーザーIDは既に登録されています。");
            return;
        }

        // パスワードはハッシュ化して保存
        User newUser = new User(id, name, pass);

        if (dao.register(newUser)) {
            response.sendRedirect("Login");
        } else {
            back(request, response, id, name, "登録に失敗しました。もう一度やり直してください。");
        }
    }

    // エラーメッセージと入力済みのid・nameを持ってJSPに戻る
    private void back(HttpServletRequest request, HttpServletResponse response,
            String id, String name, String msg) throws ServletException, IOException {
        request.setAttribute("errorMsg", msg);
        request.setAttribute("id", id);
        request.setAttribute("name", name);
        request.getRequestDispatcher(JSP).forward(request, response);
    }
}