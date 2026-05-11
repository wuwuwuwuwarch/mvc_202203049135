package servlet;


import dao.UserDAO;
import pojo.User;

import java.io.IOException; // 修正了导入的异常类名，将I0Exception改为IOException

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// 修正了类名，使其与@WebServlet注解中的值一致
@WebServlet("/QueryUserServletByUsernameAndPassword")
public class QueryUserServletByUsernameAndPassword extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // 修正了构造函数的调用，移除了错误的字符
    public QueryUserServletByUsernameAndPassword() {
        super(); // 修正了super()的调用，移除了错误的字符
        // ToDo Auto-generated constructor stub
    }

    // doGet方法，处理GET请求
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // ToDo Auto-generated method stub
        response.getWriter().append("Served at: ").append(request.getContextPath());
    }

    // doPost方法，处理POST请求
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // ToDo Auto-generated method stub
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO userDAO = new UserDAO();
        // 修正了方法调用，添加了缺失的参数分隔符
        User user = userDAO.queryUserByUsernameAndPassword(username, password);

        // 修正了if语句的条件判断，将userl=null改为user != null
        if (user != null) {
            request.getSession().setAttribute("username", user.getUsername());
            request.getRequestDispatcher("QueryAllUsersServlet").forward(request, response);
        } else {
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}
