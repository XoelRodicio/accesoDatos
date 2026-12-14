import java.math.BigDecimal;
import java.sql.*;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
            String url = "jdbc:mysql://localhost:3306/empresa_ventas";
            String user = "root";
            String pass = "abc123.";

            String sql = "{CALL obtenerSalarioMedio(?, ?)}";

            try (Connection conn = DriverManager.getConnection(url, user, pass)) {
                 CallableStatement cs = conn.prepareCall(sql);
                 System.out.println("Introduce el numero de departamento: ");
                 int depno = scanner.nextInt();
                 cs.setInt(1, depno);
                 cs.registerOutParameter(2, Types.DECIMAL);
                 cs.execute();
                 double salarioMedio = cs.getDouble(2);
                 System.out.println("Salario medio del departamento: " + depno + " es: " + salarioMedio);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
