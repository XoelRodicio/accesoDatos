import java.sql.*;

public class main {
    public static void main(String[] args) {
        String url = "jdbc:h2:./data/instituto;MODE=MySQL;DATABASE_TO_UPPER=FALSE";
        String user = "sa";
        String pass = "";

        try (Connection conexion = DriverManager.getConnection(url, user, pass);
             Statement stmt = conexion.createStatement()) {

            System.out.println("Conexión establecida correctamente con la bbdd");

            System.out.println("=== LISTADO DE EMPLEADOS ===");
            String sql = "SELECT EMP_NO, APELLIDO, OFICIO, SALARIO, DEP_NO FROM EMPRESA_VENTAS.EMPLEADOS";
            ResultSet rs = stmt.executeQuery(sql);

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
