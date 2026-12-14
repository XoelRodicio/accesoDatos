import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

        int opcion;
        do {

            System.out.println("""
                MENU
                1- AÑADIR NUEVA NOTA
                2- LISTAR NOTAS
                3- LEER NOTA
                4- EDITAR NOTA
                5- RESPALDAR NOTA
                0- SALIR
                """);

            opcion = scanner.nextInt();
            scanner.nextLine();

                switch (opcion) {
                    case 1:
                        System.out.println("Introduce la nueva nota: ");
                        int notaNueva = scanner.nextInt();
                        break;
                    case 2:

                        break;
                    case 3:

                        break;
                    case 4:

                        break;
                    case 5:

                        break;
                }
            } while (opcion != 0); {
            System.out.println("Adios");
        }

        }
    }
