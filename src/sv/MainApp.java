package sv;

//MainApp.java
//Chạy chương trình: menu console thân thiện, validate trước khi gọi DAO
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class MainApp {
 public static void main(String[] args) throws Exception {
     Scanner sc = new Scanner(System.in);
     StudentDAO dao = new StudentDAO();

     // Nếu muốn chèn mẫu tự động (chỉ chạy khi DB trống), bỏ comment dòng dưới:
     // dao.insertSampleData();

     while (true) {
         System.out.println("\n===== QUẢN LÝ SINH VIÊN =====");
         System.out.println("1. Thêm sinh viên");
         System.out.println("2. Xóa sinh viên");
         System.out.println("3. Sửa sinh viên");
         System.out.println("4. Xem tất cả");
         System.out.println("5. Xem theo lớp");
         System.out.println("6. Xem theo ngành");
         System.out.println("7. Xem theo tháng sinh");
         System.out.println("8. Sắp xếp theo điểm giảm dần");
         System.out.println("9. Chèn 10 SV mẫu (nếu cần)");
         System.out.println("0. Thoát");
         System.out.print("Chọn: ");
         String line = sc.nextLine().trim();
         if (line.isEmpty()) continue;
         int chon;
         try { chon = Integer.parseInt(line); } catch (Exception e) { System.out.println("Nhập số hợp lệ!"); continue; }

         switch (chon) {
             case 1 -> { // Thêm
                 System.out.print("Mã SV (10 chữ số): "); String ma = sc.nextLine().trim();
                 System.out.print("Họ tên: "); String ten = sc.nextLine().trim();
                 System.out.print("Ngày sinh (yyyy-MM-dd): "); String ns = sc.nextLine().trim();
                 System.out.print("Ngành (CNTT/KTPM): "); String nganh = sc.nextLine().trim();
                 System.out.print("Điểm TB (0.0-10.0): "); String ds = sc.nextLine().trim();
                 System.out.print("Lớp SH: "); String lop = sc.nextLine().trim();

                 // Validate
                 if (!Utils.isValidNganh(nganh)) { System.out.println("Ngành sai (phải là CNTT hoặc KTPM)"); break; }
                 if (!Utils.isValidMaSV(ma, nganh)) { System.out.println("Mã SV không hợp lệ cho ngành."); break; }
                 if (!Utils.isValidNgaySinh(ns)) { System.out.println("Ngày sinh hoặc tuổi không hợp lệ."); break; }
                 double diem;
                 try { diem = Double.parseDouble(ds); }
                 catch (Exception e) { System.out.println("Điểm phải là số."); break; }
                 if (!Utils.isValidDiem(diem)) { System.out.println("Điểm phải trong [0,10]"); break; }

                 Student sv = new Student(ma, Utils.chuanHoaTen(ten), LocalDate.parse(ns), nganh, diem, lop);
                 if (dao.insert(sv)) System.out.println("Thêm thành công.");
                 else System.out.println("Thêm thất bại (có thể trùng mã).");
             }

             case 2 -> { // Xóa
                 System.out.print("Nhập mã SV cần xóa: "); String ma = sc.nextLine().trim();
                 if (dao.delete(ma)) System.out.println("Xóa thành công.");
                 else System.out.println("Xóa thất bại (không tìm thấy).");
             }

             case 3 -> { // Sửa (sửa tên, điểm, lớp)
                 System.out.print("Nhập mã SV cần sửa: "); String ma = sc.nextLine().trim();
                 System.out.print("Họ tên mới: "); String ten = sc.nextLine().trim();
                 System.out.print("Điểm TB mới: "); String ds = sc.nextLine().trim();
                 System.out.print("Lớp mới: "); String lop = sc.nextLine().trim();
                 double diem;
                 try { diem = Double.parseDouble(ds); } catch (Exception e) { System.out.println("Điểm phải là số."); break; }
                 if (!Utils.isValidDiem(diem)) { System.out.println("Điểm phải trong [0,10]"); break; }
                 Student sv = new Student(ma, Utils.chuanHoaTen(ten), LocalDate.now(), "CNTT", diem, lop); 
                 // trường ngaySinh/ngành không dùng khi update (update() chỉ sửa hoTen, diemTB, lopSH)
                 if (dao.update(sv)) System.out.println("Sửa thành công.");
                 else System.out.println("Sửa thất bại (không tìm thấy mã).");
             }

             case 4 -> { List<Student> all = dao.getAll(); all.forEach(System.out::println); }

             case 5 -> {
                 System.out.print("Nhập lớp: "); String lop = sc.nextLine().trim();
                 dao.getByClass(lop).forEach(System.out::println);
             }

             case 6 -> {
                 System.out.print("Nhập ngành (CNTT/KTPM): "); String ng = sc.nextLine().trim();
                 if (!Utils.isValidNganh(ng)) { System.out.println("Ngành không hợp lệ."); break; }
                 dao.getByMajor(ng).forEach(System.out::println);
             }

             case 7 -> {
                 System.out.print("Nhập tháng (1-12): "); int th;
                 try { th = Integer.parseInt(sc.nextLine().trim()); } catch (Exception e) { System.out.println("Tháng sai"); break; }
                 dao.getByBirthMonth(th).forEach(System.out::println);
             }

             case 8 -> dao.getSortedByGPA().forEach(System.out::println);

             case 9 -> dao.insertSampleData();

             case 0 -> { System.out.println("Kết thúc."); sc.close(); return; }

             default -> System.out.println("Lựa chọn không hợp lệ.");
         }
     }
 }
}
