package controller;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.User;

import java.io.IOException;

import dao.UserDAO;

@WebServlet("/register")
public class RegisterController extends HttpServlet {
    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("views/user/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String user = request.getParameter("username");
        String pass = request.getParameter("password");
        String name = request.getParameter("fullName");

        User newUser = new User(user, pass, name);
        if (userDAO.register(newUser)) {
            response.sendRedirect("login"); // Đăng ký thành công thì chuyển về trang đăng nhập
        } else {
            request.setAttribute("error", "Đăng ký thất bại. Tên đăng nhập có thể đã tồn tại!");
            request.getRequestDispatcher("views/user/register.jsp").forward(request, response);
        }
    }
}
