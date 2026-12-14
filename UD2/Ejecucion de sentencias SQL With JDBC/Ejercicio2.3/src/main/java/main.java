import java.sql.*;

public class main {
    public static void main(String[] args) {
        String url = "jdbc:h2:./data/instituto;MODE=MySQL;DATABASE_TO_UPPER=FALSE";
        String user = "sa";
        String pass = "";

        String sql = "UPDATE EMPRESA_VENTAS.EMPLEADOS SET SALARIO = (SALARIO + SALARIO * 0.05)";

        try (Connection conn = DriverManager.getConnection(url, user, pass);
             Statement stmt = conn.createStatement()) {
            int filas = stmt.executeUpdate(sql);
            if (filas > 0)
                System.out.println("Se modificó el salario correctamente");
            else
                System.out.println("No se pudo modificar el salario");
        } catch (SQLException e) {
            System.err.println("Error ejecutando el script SQL:");
            System.err.println("Mensaje: " + e.getMessage());
            System.err.println("Código de error: " + e.getErrorCode());
        }
    }
}
