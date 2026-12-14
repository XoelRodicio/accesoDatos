import java.sql.*;

public class main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/empresa_ventas";
        String user = "root";
        String pass = "abc123.";

        String sql = "{CALL obtenerTotalEmpleados()}";
        
        try (Connection conn = DriverManager.getConnection(url, user, pass)) {
             CallableStatement cs = conn.prepareCall(sql);
             ResultSet rs = cs.executeQuery(); {

            if (rs.next()) {
                int total = rs.getInt("total");
                System.out.println("El número total de empleados es: " + total);
            }

        } }catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
