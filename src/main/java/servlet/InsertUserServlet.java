package servlet;


import dao.UserDAO;
import pojo.User;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class InsertUserServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    public InsertUserServlet(){
        super();
    }
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // ToDo: Auto-generated method stub
        response.getWriter().append("Served at: ").append(request.getContextPath());
    }

    // doPost方法，处理HTTP POST请求
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // ToDo: Auto-generated method stub
        // 从请求中获取用户名和密码
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // 创建User对象并设置用户名和密码
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);

        // 创建UserDAO对象并插入用户
        UserDAO userDAO = new UserDAO();
        userDAO.insertUser(user);
        // 请求转发到另一个Servlet
        request.getRequestDispatcher("QueryAllUsersServlet").forward(request, response);
    }
}
