import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class main {

    public static void main(String[] args) {
        String url = "jdbc:h2:./data/instituto";
        String user = "sa";
        String pass = "";

        try (Connection conexion = DriverManager.getConnection(url, user, pass);
             Statement stmt = conexion.createStatement()) {

            System.out.println("Conexión establecida correctamente con la bbdd");

            String sqlCrear = "CREATE TABLE IF NOT EXISTS ciclos ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "nombre VARCHAR(100) NOT NULL, "
                    + "grado ENUM('Medio', 'Superior') NOT NULL)";
            stmt.executeUpdate(sqlCrear);
            System.out.println("Tabla creada correctamente o ya existente");

            String[] inserts = {
                    "INSERT INTO ciclos (nombre, grado) VALUES ('DAM', 'Superior')",
                    "INSERT INTO ciclos (nombre, grado) VALUES ('SMR', 'Medio')"
            };
            for (String sql : inserts) {
                stmt.executeUpdate(sql);
                System.out.println("Registro insertado");
            }

            int filaModificada = stmt.executeUpdate("UPDATE ciclos SET nombre = 'DAW' WHERE nombre = 'DAM'");
            System.out.println("Registro modificado: " + filaModificada);

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
            System.err.println("SQLState: " + e.getSQLState());
            System.err.println("Código de error: " + e.getErrorCode());
        }
    }
}