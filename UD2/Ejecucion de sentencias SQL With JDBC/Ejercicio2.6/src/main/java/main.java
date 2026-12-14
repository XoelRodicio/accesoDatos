import java.sql.*;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/empresa_ventas";
        String user = "root";
        String pass = "abc123.";

        try (Connection conexion = DriverManager.getConnection(url, user, pass);
             Statement stmt = conexion.createStatement()) {

            System.out.println("Conexión establecida correctamente con la bbdd");

            Scanner teclado = new Scanner(System.in);

            System.out.println("=== BUSCAR EMPLEADOS ===");
            System.out.println("Introduce el numero de departamento");
            int depno = teclado.nextInt();

            String sql = "SELECT * FROM EMPRESA_VENTAS.EMPLEADOS WHERE DEP_NO = ?";
            PreparedStatement pstmt = conexion.prepareStatement(sql);
            pstmt.setInt(1, depno);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                String emp_no = rs.getString("EMP_NO");
                String apellido = rs.getString("APELLIDO");
                String oficio = rs.getString("OFICIO");
                String salario = rs.getString("SALARIO");
                String dep_no = rs.getString("DEP_NO");

                System.out.printf("Nº: %-6s | %-12s | %-15s | Salario: %-10s | Dept: %s%n", emp_no, apellido, oficio, salario, dep_no);
            }

        } catch (SQLException e) {
            System.err.println("Error ejecutando el script SQL:");
            System.err.println("Mensaje: " + e.getMessage());
            System.err.println("Código de error: " + e.getErrorCode());
        }
    }
}
