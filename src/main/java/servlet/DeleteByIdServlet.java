package servlet;

import dao.UserDAO;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class DeleteByIdServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 从请求中获取用户ID
        String idStr = request.getParameter("id");
        if (idStr != null) {
            try {
                int id = Integer.parseInt(idStr);
                UserDAO userDAO = new UserDAO();
                userDAO.deleteById(id); // 调用UserDAO中的deleteById方法
            } catch (NumberFormatException e) {
                e.printStackTrace();
                // 处理ID无效的情况，可以跳转到错误页面或显示提示信息
            }
        }

        // 删除操作完成后重定向到用户列表页面
        response.sendRedirect("QueryAllUsersServlet"); // 或相应的返回页面
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response); // 假设POST请求也对应GET请求
    }
}

