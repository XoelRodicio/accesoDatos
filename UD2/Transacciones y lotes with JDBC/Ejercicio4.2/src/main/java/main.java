import javax.swing.plaf.nimbus.State;
import java.sql.*;

public class main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/pedidos_clientes";
        String user = "root";
        String pass = "abc123.";

            try (Connection conn = DriverManager.getConnection(url, user, pass)) {
                conn.setAutoCommit(false);
                try (Statement stmt = conn.createStatement()) {
                    stmt.addBatch("INSERT INTO cliente (nombre, email) VALUES ('Pedro Sánchez', 'pedro.sanchez@gob.es')");
                    stmt.addBatch("INSERT INTO cliente (nombre, email) VALUES ('Alberto Núñez Feijóo', 'an.feijoo@partidopopular.es')");
                    stmt.addBatch("INSERT INTO cliente (nombre, email) VALUES ('Santiago Abascal', 's.abascal@voxespana.es')");
                    stmt.addBatch("INSERT INTO cliente (nombre, email) VALUES ('Ada Colau', 'ac@frenteamplio.es')");
                    stmt.addBatch("INSERT INTO cliente (nombre, email) VALUES ('Ivan Rico Olivares', 'fuckniggas@heilhitler.com')");
                    stmt.addBatch("UPDATE cliente SET email = 'pedro.sanchez@gob.es' WHERE nombre = 'Alberto Núñez Feijóo' ");

                    int[] resultados = stmt.executeBatch();
                    conn.commit();

                    for (int filas : resultados) {
                        if (filas == Statement.SUCCESS_NO_INFO) {
                            System.out.println("Operacion correcta");
                        } else {
                            System.out.println("Filas afectadas: " + filas);
                        }
                    }
                } catch (SQLException e) {
                    conn.rollback();
                    throw e;
            }
        } catch (SQLException e) {
                e.printStackTrace();
            }
    }
}

