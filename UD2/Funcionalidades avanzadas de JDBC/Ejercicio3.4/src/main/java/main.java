import java.math.BigDecimal;
import java.sql.*;
import java.util.Scanner;

public class main {
    public static void main(String[] args) throws SQLException {
        Scanner scanner = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/empresa_ventas";
        String user = "root";
        String pass = "abc123.";

        try (Connection conn = DriverManager.getConnection(url, user, pass)) {
            String sql = "SELECT * FROM empleados ORDER BY emp_no";
            try (Statement stmt = conn.createStatement(
                    ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY);

                    ResultSet rs = stmt.executeQuery(sql)) {
                    if (rs.first()) {
                        System.out.println(rs.getString("apellido"));
                    }
                    if (rs.last()) {
                        System.out.println(rs.getString("apellido"));
                    }
                    if (rs.previous()) {
                        System.out.println(rs.getString("apellido"));
                    }
                    if (rs.next()) {
                        System.out.println(rs.getString("apellido"));
                    }
                    if (rs.absolute(3)) {
                        System.out.println(rs.getString("apellido"));
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
        }
    }
}
