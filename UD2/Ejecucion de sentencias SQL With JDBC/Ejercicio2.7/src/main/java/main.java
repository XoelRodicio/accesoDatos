import com.mysql.cj.protocol.Resultset;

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

            System.out.println("=== MODIFICAR EMPLEADO ===");
            System.out.println("Introduce el numero del empleado");
            int empno = teclado.nextInt();
            String sql = "SELECT * FROM EMPLEADOS WHERE EMP_NO = ?";
            PreparedStatement pstmt = conexion.prepareStatement(sql);
            pstmt.setInt(1, empno);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                System.out.println("Introduce la comision del empleado");
                double comision = teclado.nextDouble();

                String sql2 = "UPDATE EMPRESA_VENTAS.EMPLEADOS SET COMISION = ? WHERE EMP_NO = ?";
                PreparedStatement pstmt2 = conexion.prepareStatement(sql2);
                pstmt2.setInt(2, empno);
                pstmt2.setDouble(1,comision);
                int filasInseridas = pstmt2.executeUpdate();

                if (filasInseridas > 0) {
                    System.out.println("Numero de lineas afectadas: " + filasInseridas);
                } else {
                    System.out.println("no se pudo introducir");
                }

            } else {
                System.out.println("Empleado no existe");
            }

        } catch (SQLException e) {
            System.err.println("Error ejecutando el script SQL:");
            System.err.println("Mensaje: " + e.getMessage());
            System.err.println("Código de error: " + e.getErrorCode());
        }
    }
}