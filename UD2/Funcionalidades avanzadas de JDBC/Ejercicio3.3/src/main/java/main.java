import java.math.BigDecimal;
import java.sql.*;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
            String url = "jdbc:mysql://localhost:3306/empresa_ventas";
            String user = "root";
            String pass = "abc123.";

            String sql = "{CALL incrementarSalario(?)}";

            try (Connection conn = DriverManager.getConnection(url, user, pass)) {
                 CallableStatement cs = conn.prepareCall(sql);
                 cs.setDouble(1, 12000);
                 cs.registerOutParameter(1, Types.DECIMAL);
                 cs.execute();
                 double salario = cs.getDouble(1);
                 System.out.println("Salario incrementado es: " + salario);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
