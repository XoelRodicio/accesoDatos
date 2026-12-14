import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class main {

    public static void main(String[] args) {
        String url = "jdbc:h2:mem:testdb";
        String user = "sa";
        String pass = "";

        try (Connection conexion = DriverManager.getConnection(url, user, pass);
             Statement stmt = conexion.createStatement()) {

            System.out.println("Conexión establecida correctamente con la bbdd");

            String sqlCrear = "CREATE TABLE alumnos ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "nombre VARCHAR(100) NOT NULL, "
                    + "edad INT)";
            stmt.executeUpdate(sqlCrear);
            System.out.println("Tabla creada correctamente");

            String[] inserts = {
                    "INSERT INTO alumnos (nombre, edad) VALUES ('Ana', 20)",
                    "INSERT INTO alumnos (nombre, edad) VALUES ('Luis', 22)",
                    "INSERT INTO alumnos (nombre, edad) VALUES ('Marta', 19)"
            };
            for (String sql : inserts) {
                stmt.executeUpdate(sql);
                System.out.println("Registro insertado");
            }

            int filasBorradas = stmt.executeUpdate("DELETE FROM alumnos");
            System.out.println("Registros borrados: " + filasBorradas);

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
            System.err.println("SQLState: " + e.getSQLState());
            System.err.println("Código de error: " + e.getErrorCode());
        }
    }
}