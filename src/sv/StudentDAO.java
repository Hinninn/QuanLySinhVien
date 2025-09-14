package sv;

//StudentDAO.java
//Tương tác với bảng sinhvien trong CSDL qlsv
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
 // Khai báo kết nối (URL được quản lý trong DBConnection)
 public StudentDAO() throws Exception {
     // bắt driver cho chắc (nếu thiếu jar sẽ ném ClassNotFoundException)
     try {
         Class.forName("com.mysql.cj.jdbc.Driver");
     } catch (ClassNotFoundException e) {
         System.err.println("Thiếu MySQL driver. Hãy thêm mysql-connector vào project.");
         throw e;
     }
 }

 // thêm 1 SV (giả sử đã validate trước khi gọi)
 public boolean insert(Student sv) {
     String sql = "INSERT INTO sinhvien(maSV, hoTen, ngaySinh, nganhDaoTao, diemTB, lopSH) VALUES(?,?,?,?,?,?)";
     try (Connection c = DBConnection.getConnection();
          PreparedStatement p = c.prepareStatement(sql)) {
         p.setString(1, sv.getMaSV());
         p.setString(2, Utils.chuanHoaTen(sv.getHoTen()));
         p.setDate(3, Date.valueOf(sv.getNgaySinh()));
         p.setString(4, sv.getNganh());
         p.setDouble(5, sv.getDiemTB());
         p.setString(6, sv.getLopSH());
         p.executeUpdate();
         return true;
     } catch (SQLException ex) {
         System.out.println("Lỗi insert: " + ex.getMessage());
         return false;
     }
 }

 // xóa
 public boolean delete(String maSV) {
     String sql = "DELETE FROM sinhvien WHERE maSV=?";
     try (Connection c = DBConnection.getConnection();
          PreparedStatement p = c.prepareStatement(sql)) {
         p.setString(1, maSV);
         return p.executeUpdate() > 0;
     } catch (SQLException ex) {
         System.out.println("Lỗi delete: " + ex.getMessage());
         return false;
     }
 }

 // cập nhật: sửa họ tên, điểm, lớp
 public boolean update(Student sv) {
     String sql = "UPDATE sinhvien SET hoTen=?, diemTB=?, lopSH=? WHERE maSV=?";
     try (Connection c = DBConnection.getConnection();
          PreparedStatement p = c.prepareStatement(sql)) {
         p.setString(1, Utils.chuanHoaTen(sv.getHoTen()));
         p.setDouble(2, sv.getDiemTB());
         p.setString(3, sv.getLopSH());
         p.setString(4, sv.getMaSV());
         return p.executeUpdate() > 0;
     } catch (SQLException ex) {
         System.out.println("Lỗi update: " + ex.getMessage());
         return false;
     }
 }

 // lấy tất cả
 public List<Student> getAll() {
     List<Student> list = new ArrayList<>();
     String sql = "SELECT * FROM sinhvien";
     try (Connection c = DBConnection.getConnection();
          Statement s = c.createStatement();
          ResultSet rs = s.executeQuery(sql)) {
         while (rs.next()) {
             list.add(mapRow(rs));
         }
     } catch (SQLException ex) {
         System.out.println("Lỗi getAll: " + ex.getMessage());
     }
     return list;
 }

 // lấy theo lớp
 public List<Student> getByClass(String lop) {
     List<Student> list = new ArrayList<>();
     String sql = "SELECT * FROM sinhvien WHERE lopSH=?";
     try (Connection c = DBConnection.getConnection();
          PreparedStatement p = c.prepareStatement(sql)) {
         p.setString(1, lop);
         try (ResultSet rs = p.executeQuery()) {
             while (rs.next()) list.add(mapRow(rs));
         }
     } catch (SQLException ex) {
         System.out.println("Lỗi getByClass: " + ex.getMessage());
     }
     return list;
 }

 // lấy theo ngành
 public List<Student> getByMajor(String nganh) {
     List<Student> list = new ArrayList<>();
     String sql = "SELECT * FROM sinhvien WHERE nganhDaoTao=?";
     try (Connection c = DBConnection.getConnection();
          PreparedStatement p = c.prepareStatement(sql)) {
         p.setString(1, nganh);
         try (ResultSet rs = p.executeQuery()) {
             while (rs.next()) list.add(mapRow(rs));
         }
     } catch (SQLException ex) {
         System.out.println("Lỗi getByMajor: " + ex.getMessage());
     }
     return list;
 }

 // lấy theo tháng sinh
 public List<Student> getByBirthMonth(int month) {
     List<Student> list = new ArrayList<>();
     String sql = "SELECT * FROM sinhvien WHERE MONTH(ngaySinh)=?";
     try (Connection c = DBConnection.getConnection();
          PreparedStatement p = c.prepareStatement(sql)) {
         p.setInt(1, month);
         try (ResultSet rs = p.executeQuery()) {
             while (rs.next()) list.add(mapRow(rs));
         }
     } catch (SQLException ex) {
         System.out.println("Lỗi getByBirthMonth: " + ex.getMessage());
     }
     return list;
 }

 // lấy sắp xếp theo điểm giảm dần
 public List<Student> getSortedByGPA() {
     List<Student> list = new ArrayList<>();
     String sql = "SELECT * FROM sinhvien ORDER BY diemTB DESC";
     try (Connection c = DBConnection.getConnection();
          Statement s = c.createStatement();
          ResultSet rs = s.executeQuery(sql)) {
         while (rs.next()) list.add(mapRow(rs));
     } catch (SQLException ex) {
         System.out.println("Lỗi getSortedByGPA: " + ex.getMessage());
     }
     return list;
 }

 // chèn 10 mẫu (dùng khi DB trống)
 public void insertSampleData() {
     List<Student> sample = List.of(
         new Student("4551050001", "Nguyen Van A", LocalDate.parse("2002-05-12"), "CNTT", 8.0, "D17CNTT1"),
         new Student("4551050002", "Tran Thi B", LocalDate.parse("2001-09-20"), "CNTT", 7.5, "D17CNTT1"),
         new Student("4551050003", "Le Van C", LocalDate.parse("2000-11-10"), "CNTT", 6.8, "D17CNTT1"),
         new Student("4551050004", "Pham Thi D", LocalDate.parse("2002-07-10"), "CNTT", 9.0, "D17CNTT2"),
         new Student("4551050005", "Do Van E", LocalDate.parse("2003-06-30"), "CNTT", 5.9, "D17CNTT2"),
         new Student("4551090001", "Nguyen Van F", LocalDate.parse("2002-01-15"), "KTPM", 8.7, "D17KTPM1"),
         new Student("4551090002", "Tran Van G", LocalDate.parse("2003-03-05"), "KTPM", 7.1, "D17KTPM1"),
         new Student("4551090003", "Pham Thi H", LocalDate.parse("2001-09-18"), "KTPM", 6.0, "D17KTPM1"),
         new Student("4551090004", "Bui Van I", LocalDate.parse("2000-04-25"), "KTPM", 8.5, "D17KTPM2"),
         new Student("4551090005", "Le Thi J", LocalDate.parse("2001-06-17"), "KTPM", 9.1, "D17KTPM2")
     );
     for (Student s : sample) insert(s);
     System.out.println("Đã chèn dữ liệu mẫu (10 sinh viên).");
 }

 // chuyển ResultSet -> Student
 private Student mapRow(ResultSet rs) throws SQLException {
     String ma = rs.getString("maSV");
     String ten = rs.getString("hoTen");
     LocalDate ns = rs.getDate("ngaySinh").toLocalDate();
     String nganh = rs.getString("nganhDaoTao");
     double diem = rs.getDouble("diemTB");
     String lop = rs.getString("lopSH");
     return new Student(ma, ten, ns, nganh, diem, lop);
 }
}
