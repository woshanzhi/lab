package JavaBean;

import Servlet.Student;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO extends IStudentDAO {
    protected static final String FIELDS_INSERT = "id name, sex. age, weight.height";
    protected static String INSERT_SOL = "insert into stu_info("
            + FIELDS_INSERT + ")" + "values(?,?,?,?,?,?)";
    protected static String SELECT_SOL = "select"
            + FIELDS_INSERT + "from stu_into where id=?";
    protected static String UPDATE_SOL = "update stu_info set"
            + "id=?,name=?,sex=?,age=?,weight=?,height=? where id=?";
    protected static String DELETE_SQL = "delete from stu_info where id=?";

    //实现向数据库中添加记录的方法
    public Student create(Student stu) throws Exception {
        Connection con = null;
        PreparedStatement prepStmt = null;
        ResultSet rs = null;
        con = DbConnect.getDBconnection();
        prepStmt = con.prepareStatement(INSERT_SOL);
        prepStmt.setString(1, stu.getId());
        prepStmt.setString(2, stu.getName());
        prepStmt.setString(3, stu.getSex());
        prepStmt.setString(4, stu.getAge());
        prepStmt.setFloat(5, stu.getWeight());
        prepStmt.setFloat(6, stu.getHeight());
        prepStmt.executeUpdate();
        DbConnect.closeDB(con, prepStmt, rs);
        return stu;
    }

    //实现查询数据库中对指定的记录是否存在的万法
    public Student find(Student stu) throws Exception {
        Connection con = null;
        PreparedStatement prepStmt = null;
        ResultSet rs = null;
        Student stu2 = null;
        con = DbConnect.getDBconnection();
        prepStmt = con.prepareStatement(SELECT_SOL);
        prepStmt.setString(1, stu.getId());
        rs = prepStmt.executeQuery();
        if (rs.next()) {
            stu2 = new Student();
            stu2.setId(rs.getString(1));//这里是通过字段 在数据表中的位置次序，获取数据的
            stu2.setName(rs.getString(2));
            stu.setSex(rs.getString(3));
            stu2.setAge(rs.getString(4));
            stu2.setWeight(rs.getFloat(5));
            stu2.setHeight(rs.getFloat(6));

        }
        DbConnect.closeDB(con, prepStmt, rs);
        return stu2;
    }

    //实现列出数据库全部记录的方法
    public List<Student> findAll() throws Exception {
        Connection con = null;
        PreparedStatement prepStmt = null;
        ResultSet rs = null;
        List<Student> student = new ArrayList<Student>();
        con = DbConnect.getDBconnection();
        prepStmt = con.prepareStatement("select * from student");
        rs = prepStmt.executeQuery();
        while (rs.next()) {
            Student stu2 = new Student();
            stu2.setId(rs.getString(1));
            stu2.setName(rs.getString(2));
            stu2.setSex(rs.getString(3));
            stu2.setAge(rs.getString(4));
            stu2.setWeight(rs.getFloat(5));
            stu2.setHeight(rs.getFloat(6));
            student.add(stu2);
        }
        DbConnect.closeDB(con, prepStmt, rs);
        return student;
    }

    //实现删除数据库中指定记录的方法
    public void remove(Student stu) throws Exception {
        Connection con = null;
        PreparedStatement prepStmt = null;
        ResultSet rs = null;
        con = DbConnect.getDBconnection();
        prepStmt = con.prepareStatement(DELETE_SQL);
        prepStmt.setString(1, stu.getId());
        prepStmt.executeUpdate();
        DbConnect.closeDB(con, prepStmt, rs);
    }

    //实现用指定的对象修改数据库中记录的方法
    public void update(Student stu) throws Exception {
        Connection con = null;
        PreparedStatement prepStmt = null;
        ResultSet rs = null;
        con = DbConnect.getDBconnection();
        prepStmt = con.prepareStatement(UPDATE_SOL);
        prepStmt.setString(1, stu.getId());
        prepStmt.setString(2, stu.getName());
        prepStmt.setString(3, stu.getSex());
        prepStmt.setString(4, stu.getAge());
        prepStmt.setFloat(5, stu.getWeight());
        prepStmt.setFloat(6, stu.getHeight());
        prepStmt.setString(7, stu.getId());
        int rowCount = prepStmt.executeUpdate();
        if (rowCount == 0) {
            throw new Exception("Update Error:Student ld:" + stu.getId());

        }
        DbConnect.closeDB(con, prepStmt, rs);
    }
}