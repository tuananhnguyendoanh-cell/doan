package quanly;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KetNoiCSDL {
    public static Connection getConnection() {
        String url = "jdbc:sqlserver://NGUYENNAMHAI\\SQLEXPRESS:1433;"
                   + "databaseName=QL_SinhVien;"
                   + "encrypt=true;trustServerCertificate=true;";
        String user = "sa";
        String password = "000000";
        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Kết nối thành công!");
            return conn;
        } catch (SQLException e) {
            System.out.println("Kết nối thất bại: " + e.getMessage());
            return null;
        }
    }
    public static void main(String[] args) {
        getConnection();
    }
}