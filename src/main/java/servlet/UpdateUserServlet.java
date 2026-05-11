package servlet;

import dao.UserDAO;
import pojo.User;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class UpdateUserServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        int id = Integer.parseInt(request.getParameter("id"));
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        User user = new User();
        user.setId(id);
        user.setUsername(username);
        user.setPassword(password);

        UserDAO userDAO = new UserDAO();
        userDAO.updateUser(user);

        response.sendRedirect("QueryAllUsersServlet"); // 更新后重定向回用户列表
    }
}

