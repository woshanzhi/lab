package JavaBean;
import java.sql.*;
public class DbUtil {
    private Connection con = null;
    private PreparedStatement pstm = null;
    private ResultSet rs = null;

    //设计对数据库记录变更的方法，其中查询 SQL 语句作为方法的形参
    public int updateSQL(String sql) {
        int n = -1;
        try {
            con = DbConnect.getDBconnection();
            pstm = con.prepareStatement(sql);
            n = pstm.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        DbConnect.closeDB(con, pstm, rs);
        return n;
    }

    public ResultSet QuerySQL(String sql) {
        try {
            con = DbConnect.getDBconnection();
            pstm = con.prepareStatement(sql);
            rs = pstm.executeQuery();
            return rs;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}