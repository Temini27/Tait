package controller;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.User;

import java.io.IOException;

import dao.UserDAO;

@WebServlet("/login")
public class LoginController extends HttpServlet {
    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Trỏ chính xác vào đường dẫn thư mục views/user/
        request.getRequestDispatcher("views/user/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String user = request.getParameter("username");
        String pass = request.getParameter("password");

        User account = userDAO.login(user, pass);
        if (account != null) {
            HttpSession session = request.getSession();
            session.setAttribute("currentUser", account);
            response.sendRedirect("employee?action=list"); // Đăng nhập xong đẩy sang trang danh sách
        } else {
            request.setAttribute("error", "Tài khoản hoặc mật khẩu không đúng!");
            request.getRequestDispatcher("views/user/login.jsp").forward(request, response);
        }
    }
}