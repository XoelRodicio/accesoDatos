import java.io.*;
import java.util.Scanner;

public class Main {
    private static final int TITULO_LONG = 30;
    private static final int AUTOR_LONG = 50;
    private static final int REGISTRO_SIZE = 4 + (TITULO_LONG * 2) + (AUTOR_LONG * 2) + 8 + 4;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try (RandomAccessFile raf = new RandomAccessFile("src/biblioteca.dat", "rw")) {

            int opcion;
            do {
                System.out.println("""
                        \nELIGE UNA OPCION
                        1- ALTAS
                        2- LISTADO COMPLETO Y VALORACION TOTAL DEL INVENTARIO
                        3- CONSULTAS
                        4- MODIFICACIONES
                        5- SALIR
                        """);
                opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1:
                        int id = (int) (raf.length() / REGISTRO_SIZE) + 1;
                        raf.seek(raf.length());
                        char continuar;

                        do {
                            System.out.println("\nIntroducir datos del libro (ID: " + id + ")");
                            System.out.print("Título: ");
                            String altaTitulo = scanner.nextLine();

                            System.out.print("Autor: ");
                            String altaAutor = scanner.nextLine();

                            System.out.print("Precio: ");
                            double altaPrecio = scanner.nextDouble();

                            System.out.print("Cantidad: ");
                            int altaCantidad = scanner.nextInt();
                            scanner.nextLine();

                            raf.writeInt(id);

                            StringBuffer sbTitulo = new StringBuffer(altaTitulo);
                            sbTitulo.setLength(TITULO_LONG);
                            raf.writeChars(sbTitulo.toString());

                            StringBuffer sbAutor = new StringBuffer(altaAutor);
                            sbAutor.setLength(AUTOR_LONG);
                            raf.writeChars(sbAutor.toString());

                            raf.writeDouble(altaPrecio);
                            raf.writeInt(altaCantidad);

                            id++;

                            System.out.print("¿Deseas introducir otro libro? (s/n): ");
                            String entrada = scanner.nextLine().toLowerCase();

                            if (!entrada.isEmpty()) {
                                continuar = entrada.charAt(0);
                            } else {
                                continuar = 'n';
                            }

                        } while (continuar == 's');

                        System.out.println("Ficheiro escrito con éxito.");
                        System.out.println("---------------------------------------------------");
                        break;
                    case 2:
                        System.out.println("LISTADO DE LIBROS");
                        double valorInventario = 0;
                        raf.seek(0);

                        if (raf.length() == 0) {
                            System.out.println("El archivo está vacío. No hay libros registrados.");
                            System.out.println("---------------------------------------------------");
                            break;
                        }

                        while (raf.getFilePointer() < raf.length()) {

                            int listarId = raf.readInt();

                            char[] tituloChars = new char[TITULO_LONG];
                            for (int i = 0; i < TITULO_LONG; i++) {
                                tituloChars[i] = raf.readChar();
                            }

                            char[] autorChars = new char[AUTOR_LONG];
                            for (int i = 0; i < AUTOR_LONG; i++) {
                                autorChars[i] = raf.readChar();
                            }

                            String titulo = new String(tituloChars).replace("\u0000", "").trim();
                            String autor = new String(autorChars).replace("\u0000", "").trim();
                            double precio = raf.readDouble();
                            int cantidad = raf.readInt();
                            double valoracion = precio * cantidad;
                            System.out.println(valoracion);

                            System.out.printf("ID: %d | Nombre: %s | Autor: %s | Precio: %.2f | Cantidad: %d | Valoracion: %.2f%n", listarId, titulo, autor, precio, cantidad, valoracion);
                            valorInventario += valoracion;
                        }
                        System.out.println("---------------------------------------------------");
                        System.out.println("VALORACION INVENTARIO");
                        System.out.println(valorInventario);
                        System.out.println("---------------------------------------------------");
                        break;

                    case 3:
                        System.out.println("CONSULTA DE LIBROS");

                        if (raf.length() == 0) {
                            System.out.println("El archivo está vacío. No hay libros registrados.");
                            System.out.println("---------------------------------------------------");
                            break;
                        }

                        int opcion2;
                        do {
                            System.out.println("""
                                    \nELIGE UNA OPCION
                                    1- BUSQUEDA POR ID
                                    2- BUSQUEDA POR AUTOR
                                    3- SALIR
                                    """);
                            opcion2 = scanner.nextInt();
                            scanner.nextLine();

                            switch (opcion2) {
                                case 1:
                                    System.out.println("Introduce el ID del libro que quieres buscar: ");
                                    int idBuscar = scanner.nextInt();
                                    scanner.nextLine();

                                    raf.seek(0);
                                    boolean encontradoId = false;

                                    while (raf.getFilePointer() < raf.length()) {
                                        int idListar = raf.readInt();

                                        char[] tituloCharsConsulta = new char[TITULO_LONG];
                                        for (int i = 0; i < TITULO_LONG; i++) {
                                            tituloCharsConsulta[i] = raf.readChar();
                                        }
                                        char[] autorCharsConsulta = new char[AUTOR_LONG];
                                        for (int i = 0; i < AUTOR_LONG; i++) {
                                            autorCharsConsulta[i] = raf.readChar();
                                        }
                                        double precioConsulta = raf.readDouble();
                                        int cantidadConsulta = raf.readInt();

                                        if (idBuscar == idListar) {
                                            String tituloConsulta = new String(tituloCharsConsulta).replace("\u0000", "").trim();
                                            String autorConsulta = new String(autorCharsConsulta).replace("\u0000", "").trim();

                                            System.out.printf("ID: %d | Nombre: %s | Autor: %s | Precio: %.2f | Cantidad: %d%n", idListar, tituloConsulta, autorConsulta, precioConsulta, cantidadConsulta);
                                            System.out.println("---------------------------------------------------");
                                            encontradoId = true;
                                            break;
                                        }
                                    }

                                    if (!encontradoId) {
                                        System.out.println("No existe ningun libro con el ID: " + idBuscar);
                                        System.out.println("---------------------------------------------------");
                                    }
                                    break;

                                case 2:
                                    System.out.println("Introduce el autor del libro que quieres buscar: ");
                                    String autorBuscar = scanner.nextLine();

                                    raf.seek(0);
                                    boolean encontradoAutor = false;

                                    while (raf.getFilePointer() < raf.length()) {
                                        int idListar2 = raf.readInt();

                                        char[] tituloTmp = new char[TITULO_LONG];
                                        for (int i = 0; i < TITULO_LONG; i++) {
                                            tituloTmp[i] = raf.readChar();
                                        }

                                        char[] autorCharsConsulta = new char[AUTOR_LONG];
                                        for (int i = 0; i < AUTOR_LONG; i++) {
                                            autorCharsConsulta[i] = raf.readChar();
                                        }

                                        double precioConsulta = raf.readDouble();
                                        int cantidadConsulta = raf.readInt();

                                        String autorConsulta = new String(autorCharsConsulta).replace("\u0000", "").trim();
                                        String tituloConsulta = new String(tituloTmp).replace("\u0000", "").trim();

                                        if (autorBuscar.equalsIgnoreCase(autorConsulta)) {
                                            System.out.printf("ID: %d | Nombre: %s | Autor: %s | Precio: %.2f | Cantidad: %d%n", idListar2, tituloConsulta, autorConsulta, precioConsulta, cantidadConsulta);
                                            System.out.println("---------------------------------------------------");
                                            encontradoAutor = true;
                                        }
                                    }

                                    if (!encontradoAutor) {
                                        System.out.println("No existe ningun libro con el autor: " + autorBuscar);
                                        System.out.println("---------------------------------------------------");
                                    }
                                    break;
                            }
                        } while (opcion2 != 3);
                        break;

                    case 4:
                        System.out.println("MODIFICACIÓN DE LIBROS");
                        raf.seek(0);

                        if (raf.length() == 0) {
                            System.out.println("El archivo está vacío. No hay libros registrados.");
                            System.out.println("---------------------------------------------------");
                            break;
                        }

                        System.out.println("Introduce el ID del libro que quieres modificar: ");
                        int idBuscar = scanner.nextInt();
                        scanner.nextLine();

                        double nuevoPrecio;
                        int nuevaCantidad;
                        boolean encontrado = false;

                        for (long i = 0; i < raf.length(); i += REGISTRO_SIZE) {
                            raf.seek(i);
                            int idListar = raf.readInt();

                            if (idBuscar == idListar) {
                                raf.seek(i + 4 + (TITULO_LONG * 2) + (AUTOR_LONG * 2));

                                System.out.println("Introduce el nuevo precio: ");
                                nuevoPrecio = scanner.nextDouble();
                                System.out.println("Introduce la nueva cantidad: ");
                                nuevaCantidad = scanner.nextInt();
                                scanner.nextLine();

                                raf.writeDouble(nuevoPrecio);
                                raf.writeInt(nuevaCantidad);
                                System.out.println("Libro modificado correctamente");
                                System.out.println("---------------------------------------------------");
                                encontrado = true;
                                break;
                            }
                        }

                        if (!encontrado) {
                            System.out.println("No hay libros con ese codigo");
                            System.out.println("---------------------------------------------------");
                        }
                        break;
                }
            } while (opcion != 5);
            {
                System.out.println("Adios");
            }
        } catch (IOException e) {
            System.out.println("Erro ao escribir o ficheiro: " + e.getMessage());
        }
    }
}