package sv;

//Student.java
//Lưu thông tin 1 sinh viên
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Student {
 private String maSV;        // mã sinh viên
 private String hoTen;       // họ tên (đã chuẩn hóa)
 private LocalDate ngaySinh; // ngày sinh
 private String nganh;       // CNTT hoặc KTPM
 private double diemTB;      // điểm trung bình
 private String lopSH;       // lớp sinh hoạt

 // constructor
 public Student(String maSV, String hoTen, LocalDate ngaySinh,
                String nganh, double diemTB, String lopSH) {
     this.maSV = maSV;
     this.hoTen = hoTen;
     this.ngaySinh = ngaySinh;
     this.nganh = nganh;
     this.diemTB = diemTB;
     this.lopSH = lopSH;
 }

 // getters
 public String getMaSV() { return maSV; }
 public String getHoTen() { return hoTen; }
 public LocalDate getNgaySinh() { return ngaySinh; }
 public String getNganh() { return nganh; }
 public double getDiemTB() { return diemTB; }
 public String getLopSH() { return lopSH; }

 // setters (khi cần sửa)
 public void setHoTen(String hoTen) { this.hoTen = hoTen; }
 public void setDiemTB(double diemTB) { this.diemTB = diemTB; }
 public void setLopSH(String lopSH) { this.lopSH = lopSH; }

 // hiển thị cho console
 @Override
 public String toString() {
     DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
     return String.format("%s | %s | %s | %s | %.2f | %s",
             maSV, hoTen, ngaySinh.format(fmt), nganh, diemTB, lopSH);
 }
}
