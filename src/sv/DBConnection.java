package sv;

//DBConnection.java
//Trả về Connection để dùng chung trong DAO
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
 // Sửa URL/USER/PASS nếu môi trường của bạn khác
 private static final String URL = "jdbc:mysql://localhost:3306/qlsv?useSSL=false&serverTimezone=UTC";
 private static final String USER = "root";
 private static final String PASS = ""; // nếu XAMPP có pass thì sửa vào

 // Trả về Connection; ném SQLException nếu lỗi
 public static Connection getConnection() throws SQLException {
     return DriverManager.getConnection(URL, USER, PASS);
 }
}
