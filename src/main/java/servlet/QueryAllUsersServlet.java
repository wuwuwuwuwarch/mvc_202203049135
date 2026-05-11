package servlet;

import dao.UserDAO;
import pojo.User;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpServlet;
import java.io.IOException;
import java.util.List;

public class QueryAllUsersServlet extends HttpServlet {
    private static final long serialVersionUID=1L;
    public QueryAllUsersServlet(){
        super();
    }
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // ToDo Auto-generated method stub
        // 创建userDAO对象
        UserDAO userDAO = new UserDAO();
        // 调用queryAll()方法，将结果赋给listUsers对象
        List<User> listUsers = userDAO.queryAll();
        // 将listUsers对象保存为request域变量，变量名为listUsers
        request.setAttribute("listUsers", listUsers);
        // 跳转到index.jsp页面
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
    protected void doPost(HttpServletRequest request,HttpServletResponse response)throws ServletException, IOException{
        doGet(request,response);
    }
}
