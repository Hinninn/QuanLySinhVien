package sv;

//Utils.java
//Các hàm tiện ích: chuẩn hóa tên, kiểm tra mã, ngày, điểm, ngành
import java.time.LocalDate;
import java.time.Period;
import java.util.Locale;

public class Utils {
 // chuẩn hóa tên: viết hoa chữ cái đầu mỗi từ
 public static String chuanHoaTen(String ten) {
     if (ten == null) return "";
     ten = ten.trim().toLowerCase(Locale.ROOT);
     String[] parts = ten.split("\\s+");
     StringBuilder sb = new StringBuilder();
     for (String p : parts) {
         if (p.length() == 0) continue;
         sb.append(Character.toUpperCase(p.charAt(0)));
         if (p.length() > 1) sb.append(p.substring(1));
         sb.append(" ");
     }
     return sb.toString().trim();
 }

 // kiểm tra mã SV: 10 chữ số, bắt đầu bằng 455105 (CNTT) hoặc 455109 (KTPM)
 public static boolean isValidMaSV(String ma, String nganh) {
     if (ma == null || nganh == null) return false;
     if (!ma.matches("\\d{10}")) return false;
     if ("CNTT".equals(nganh)) return ma.startsWith("455105");
     if ("KTPM".equals(nganh)) return ma.startsWith("455109");
     return false;
 }

 // kiểm tra ngày sinh và tuổi (yyyy-MM-dd)
 public static boolean isValidNgaySinh(String s) {
     try {
         LocalDate d = LocalDate.parse(s); // format yyyy-MM-dd
         int age = Period.between(d, LocalDate.now()).getYears();
         return age >= 15 && age <= 110;
     } catch (Exception e) {
         return false;
     }
 }

 // kiểm tra điểm [0,10]
 public static boolean isValidDiem(double d) {
     return d >= 0.0 && d <= 10.0;
 }

 // kiểm tra ngành
 public static boolean isValidNganh(String nganh) {
     return "CNTT".equals(nganh) || "KTPM".equals(nganh);
 }
}
