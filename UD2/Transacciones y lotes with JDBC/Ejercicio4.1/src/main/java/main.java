import java.sql.*;

public class main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/pedidos_clientes";
        String user = "root";
        String pass = "abc123.";

            try (Connection conn = DriverManager.getConnection(url, user, pass)) {
                try (PreparedStatement ps = conn.prepareStatement("INSERT INTO Cliente (nombre, email) VALUES (?, ?)",Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, "Charlie Kirk");
                ps.setString(2, "Charlie@kirk.com");
                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        int idGenerado = rs.getInt(1);
                        System.out.println("ID generado con éxito: " + idGenerado);

                        String sql = ("INSERT INTO Pedido (cliente_id, descripcion) VALUES (?, ?)");
                        PreparedStatement ps2 = conn.prepareStatement(sql);

                        ps2.setInt(1, idGenerado);
                        ps2.setString(2, "Patatas");
                        ps2.executeUpdate();
                        System.out.println("Pedido 1 insertado");

                        ps2.setInt(1, idGenerado);
                        ps2.setString(2, "Cebolla");
                        ps2.executeUpdate();
                        System.out.println("Pedido 2 insertado");

                        conn.commit();
                        System.out.println("Transacción completada y guardada con éxito.");
                    }
                }

                } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        } catch (SQLException e) {e.printStackTrace();}
    }
}

