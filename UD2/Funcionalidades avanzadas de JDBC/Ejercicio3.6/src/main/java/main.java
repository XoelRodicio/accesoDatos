import java.sql.*;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/empresa_ventas";
        String user = "root";
        String pass = "abc123.";

        String sql = "INSERT INTO categorias(nombre) VALUES (?)";

        try (Connection conn = DriverManager.getConnection(url, user, pass);
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, "Charlie Kirk");

            int filas = ps.executeUpdate();

            if (filas == 0) {
                throw new SQLException("No se ha insertado ningún registro.");
            }

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int idGenerado = rs.getInt(1);
                    System.out.println("ID generado con éxito: " + idGenerado);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error en la base de datos:");
            e.printStackTrace();
        }
    }
}
