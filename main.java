import java.sql.*;

public class Main {
    public static void main(String[] args) {
        // ثغرة 1: كلمة مرور مكتوبة صراحة (Hardcoded Password)
        String pass = "admin123"; 
        
        // ثغرة 2: استخدام متغيرات في الاستعلام مباشرة (SQL Injection)
        String query = "SELECT * FROM users WHERE username = '" + args[0] + "'";
        
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/db", "root", pass);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}