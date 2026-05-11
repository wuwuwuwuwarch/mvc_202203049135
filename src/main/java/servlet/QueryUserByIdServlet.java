package servlet;

import dao.UserDAO;
import pojo.User;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class QueryUserByIdServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 处理客户端请求查询指定ID的记录
        // ToDo Auto-generated method stub（这行是注释，可以保留或删除）
        String id = request.getParameter("id");
        UserDAO userDAO = new UserDAO();
        User user = userDAO.queryUserById(Integer.parseInt(id));
        if (user != null) {
            request.setAttribute("user", user);
            request.getRequestDispatcher("editForm.jsp").forward(request, response);
        } else {
            response.sendRedirect("error.jsp");
        }
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}