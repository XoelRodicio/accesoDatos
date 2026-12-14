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
            String sql = "SELECT emp_no, apellido, salario FROM empleados";
            try (Statement stmt = conn.createStatement(
                    ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_UPDATABLE);
                    ResultSet rs = stmt.executeQuery(sql)) {
                if (rs.first()) {
                    System.out.println(rs.getString("apellido"));
                    System.out.println(rs.getDouble("salario"));
                    BigDecimal salarioActual = rs.getBigDecimal("salario");
                    BigDecimal salarioAumentado = salarioActual.multiply(new BigDecimal(1.10));
                    rs.updateBigDecimal("salario", salarioAumentado);
                    rs.updateRow();
                    System.out.println(rs.getString("apellido"));
                    System.out.println(rs.getDouble("salario"));
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
