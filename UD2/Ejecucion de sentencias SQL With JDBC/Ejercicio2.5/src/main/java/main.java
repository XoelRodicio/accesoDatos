import java.sql.*;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/empresa_ventas";
        String user = "root";
        String pass = "abc123.";

        try (Connection conexion = DriverManager.getConnection(url, user, pass);
             Statement stmt = conexion.createStatement()) {

            System.out.println("Conexión establecida correctamente con la bbdd");

            Scanner teclado = new Scanner(System.in);

            System.out.println("=== INSERTAR EMPLEADO ===");
            System.out.println("Introduce el numero del empleado");
            int empno = teclado.nextInt();
            teclado.nextLine();
            System.out.println("Introduce el apellido del empleado:");
            String apellido = teclado.nextLine();
            System.out.println("Introduce el oficio del empleado");
            String oficio = teclado.nextLine();
            System.out.println("Introduce el salario del empleado");
            double salario = teclado.nextDouble();
            System.out.println("Introduce el numero de departamento del empleado");
            int depno = teclado.nextInt();

            String sql = "INSERT INTO EMPRESA_VENTAS.EMPLEADOS (EMP_NO, APELLIDO, OFICIO, SALARIO, DEP_NO) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conexion.prepareStatement(sql);
            pstmt.setInt(1, empno);
            pstmt.setString(2, apellido);
            pstmt.setString(3, oficio);
            pstmt.setDouble(4,salario);
            pstmt.setInt(5,depno);
            int filasInseridas = pstmt.executeUpdate();

            if (filasInseridas > 0) {
                System.out.println("Se introdujo el empleado correctamente");
            } else {
                System.out.println("no se pudo introducir");
            }

        } catch (SQLException e) {
            System.err.println("Error ejecutando el script SQL:");
            System.err.println("Mensaje: " + e.getMessage());
            System.err.println("Código de error: " + e.getErrorCode());
        }
    }
}