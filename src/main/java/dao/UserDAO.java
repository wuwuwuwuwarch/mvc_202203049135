package dao;

import pojo.User;
import util.DataBaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


// 实现数据库的增删改查操作
public class UserDAO {
    // 添加记录
    public void insertUser(User user) {
        String sql = "insert into user(username,password) values(?,?)";
        DataBaseConnection dbc = null;
        Connection conn = null;
        PreparedStatement pstmt = null;
        // 下面是针对数据库的具体操作
        // 连接数据库
        dbc = new DataBaseConnection();
        conn = dbc.getConnection();
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            // 进行数据库的更新操作
            pstmt.executeUpdate();
            pstmt.close();
        } catch (Exception e) {
            // ToDo Auto-generated catch block
            e.printStackTrace();
        } finally {
            dbc.close();
        }
    }

    //根据用户名和密码查询用户
    public User queryUserByUsernameAndPassword(String username,String password){
        String sql="select * from user where username=? and password=?";
        DataBaseConnection dbc=null;
        Connection conn=null;
        PreparedStatement pstmt=null;



        dbc=new DataBaseConnection();
        conn= dbc.getConnection();
        User user=null;
        try{
            pstmt=conn.prepareStatement(sql);
            pstmt.setString(1,username);
            pstmt.setString(2,password);
            ResultSet rs=pstmt.executeQuery();

            if(rs.next()){

                user=new User();
                user.setId(rs.getInt(1));
                user.setUsername(rs.getString(2));
                user.setPassword(rs.getString(3));
            }
        }catch (SQLException e){

            e.printStackTrace();
        }finally {

            dbc.close();
        }

        return user;
    }

    // 删除记录
    public void deleteById(int id) {
        String sql = "delete from user where id=?";
        DataBaseConnection dbc = null;
        Connection conn = null;
        PreparedStatement pstmt = null;

        // 下面是针对数据库的具体操作
        // 连接数据库
        dbc = new DataBaseConnection();
        conn = dbc.getConnection();
        try {
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            // 进行数据库更新操作
            pstmt.executeUpdate();
            pstmt.close();
        } catch (Exception e) {
            // ToDo Auto-generated catch block
            e.printStackTrace();
        } finally {
            // 关闭数据库连接
            if (dbc != null) {
                dbc.close();
            }
        }
    }
    // 修改记录操作
    public void updateUser(User user) {
        String sql = "UPDATE user SET username=?, password=? WHERE id=?";
        DataBaseConnection dbc = new DataBaseConnection();
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = dbc.getConnection();
            // 检查连接是否成功
            if (conn == null) {
                System.out.println("数据库连接失败，无法进行更新操作！");
                return; // 终止方法
            }

            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            pstmt.setInt(3, user.getId());

            // 执行更新操作并获取受影响的行数
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("用户更新成功，ID: " + user.getId());
            } else {
                System.out.println("未找到匹配的用户进行更新，ID: " + user.getId());
            }
        } catch (SQLException e) {
            System.out.println("数据库操作出错: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // 关闭PreparedStatement
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    System.out.println("关闭PreparedStatement失败: " + e.getMessage());
                }
            }

            // 关闭DatabaseConnection
            dbc.close(); // 关闭连接，无需检查是否为null，因为在构造函数中已处理
        }
    }


    // 按ID查询
    public User queryUserById(int id) {
        User user = null;
        String sql = "SELECT * FROM user WHERE id=?";
        DataBaseConnection dbc = null;
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            dbc = new DataBaseConnection();
            conn = dbc.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            // 在实际应用中，应该记录日志或执行其他恢复操作
        } finally {
            try {
                if (rs != null) rs.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            try {
                if (pstmt != null) pstmt.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            if (dbc != null) {
                dbc.close(); // 假设这会关闭Connection，或者您应该直接关闭conn
            }
        }
        return user;
    }
    // 查询所有记录
    public List<User> queryAll() {
        List<User> listAll = new ArrayList<User>();
        String sql = "select * from user";
        DataBaseConnection dbc = null;
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        // 下面是针对数据库的具体操作
        try {
            dbc = new DataBaseConnection();
            conn = dbc.getConnection();
            pstmt = conn.prepareStatement(sql);
            // 进行数据库查询操作
            rs = pstmt.executeQuery();
            while (rs.next()) {
                // 查询出所有记录，通过循环将每一条记录各个字段的值赋给user对象
                User user = new User();
                user.setId(rs.getInt("id")); // 通常建议使用列名获取数据以提高代码可读性和健壮性
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                // 将user对象添加到List对象中
                listAll.add(user);
            }
            // 注意：rs.close() 和 pstmt.close() 应该在while循环外部且在finally块之前关闭，但按照您的图片理解信息，它们被放在了循环内部，这可能是一个错误。
            // 为了保持与图片理解信息的一致性，这里暂时保留在循环内部，但建议在实际开发中移至外部。
        } catch (Exception e) {
            // ToDo: Auto-generated catch block - 应添加更具体的异常处理逻辑
            e.printStackTrace();
        } finally {
            // 关闭资源
            try {
                if (rs != null) rs.close(); // 关闭ResultSet
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            try {
                if (pstmt != null) pstmt.close(); // 关闭PreparedStatement
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            // 假设dbc.close()也会关闭conn，但最好确认DataBaseConnection类的实现
            if (dbc != null) {
                dbc.close(); // 关闭数据库连接
            }
        }
        return listAll;
    }


}

