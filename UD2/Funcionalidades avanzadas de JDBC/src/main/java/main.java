import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.CallableStatement;
import java.sql.Types;
import java.sql.SQLException;

public class main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/empresa_ventas";
        String user = "root";
        String pass = "abc123.";

        // Sintaxis para invocar el procedimiento almacenado con un parámetro
        String sql = "{call ObtenerTotalEmpleados(?)}";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             CallableStatement cstmt = conn.prepareCall(sql)) {

            // 1. Registrar el parámetro de salida (el primer '?' es el índice 1)
            cstmt.registerOutParameter(1, Types.INTEGER);

            // 2. Ejecutar el procedimiento almacenado
            cstmt.execute();

            // 3. Obtener el resultado del parámetro de salida
            int totalEmpleados = cstmt.getInt(1);

            // 4. Mostrar el resultado por consola
            System.out.println("El número total de empleados es: " + totalEmpleados);

        } catch (SQLException e) {
            System.err.println("Error al interactuar con la base de datos: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
