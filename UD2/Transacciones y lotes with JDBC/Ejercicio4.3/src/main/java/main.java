import java.sql.*;

public class main { // Mantengo el nombre 'main' en minúscula tal como lo tenías
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/pedidos_clientes";
        String user = "root";
        String pass = "abc123.";

        try (Connection conn = DriverManager.getConnection(url, user, pass)) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement("INSERT INTO cliente (nombre, email) VALUES (?, ?)")) {
                
                ps.setString(1, "Ana");
                ps.setString(2, "anamarrana@gmail.com");
                ps.executeUpdate();

                Savepoint sp = conn.setSavepoint("DespuesAna");

                try {
                    ps.setString(1, "Luis");
                    ps.setString(2, "anamarrana@gmail.com");
                    ps.executeUpdate();
                } catch (SQLException e) {
                    System.out.println("Mensaje de error: " + e.getMessage());
                    System.out.println("SQLState: " + e.getSQLState());

                    if (e.getSQLState() != null && e.getSQLState().startsWith("23")) {
                        System.out.println("-> Violación de integridad detectada (Clase 23). Aplicando rollback parcial...");
                        conn.rollback(sp);
                    } else {
                        throw e;
                    }
                }

                ps.setString(1, "Marta");
                ps.setString(2, "martarta@gmail.com");
                ps.executeUpdate();

                conn.commit();
                System.out.println("Transacción confirmada con éxito");

            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
