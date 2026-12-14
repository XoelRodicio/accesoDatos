import java.sql.*;

public class main {
    public static void main(String[] args) {
        String url = "jdbc:h2:./data/instituto;MODE=MySQL;DATABASE_TO_UPPER=FALSE";
        String user = "sa";
        String pass = "";

        String sql = "INSERT INTO EMPRESA_VENTAS.DEPARTAMENTOS (DEP_NO, DNOMBRE, LOCALIDAD)" +
                "VALUES(55, 'INFORMATICA', 'OURENSE')";

        try (Connection conn = DriverManager.getConnection(url, user, pass);
             Statement stmt = conn.createStatement()) {
            int filas = stmt.executeUpdate(sql);
            if (filas > 0)
                System.out.println("Se añadio correctamente el departamento");
            else
                System.out.println("Departamento con ese ID ya existe");
        } catch (SQLException e) {
            System.err.println("Error ejecutando el script SQL:");
            System.err.println("Mensaje: " + e.getMessage());
            System.err.println("Código de error: " + e.getErrorCode());
        }
    }
}
