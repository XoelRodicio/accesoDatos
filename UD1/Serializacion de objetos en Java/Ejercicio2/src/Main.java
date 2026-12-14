import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        File fichero = new File("Ejercicio2/src/libros.dat");

        try {
            if (fichero.createNewFile()) {
                System.out.println("Fichero creado: " + fichero.getName());
            } else {
                System.out.println("El fichero ya existe.");
            }
        } catch (Exception e) {
            System.out.println("Error al verificar/crear el fichero: " + e.getMessage());
        }

        ArrayList<Libro> listaLibros = new ArrayList<>();

            try (ObjectInputStream leerFichero = new ObjectInputStream(new FileInputStream(fichero))) {
                listaLibros = (ArrayList<Libro>) leerFichero.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Error al cargar los datos iniciales: " + e.getMessage());
            }

        int opcion;
        do {
            System.out.println("""
                    Elige una opcion
                    -----------------------
                    1. Insertar nuevo libro
                    2. Listar libros guardados
                    3. Consultar libro
                    0. Salir
                    ----------------------
                    """);
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("REGISTRAR NUEVO LIBRO");

                    System.out.print("Introduce el título del libro: ");
                    String titulo = scanner.nextLine();

                    System.out.print("Introduce el autor: ");
                    String autor = scanner.nextLine();

                    System.out.print("Introduce el ISBN: ");
                    String isbn = scanner.nextLine();

                    System.out.print("Introduce el precio: ");
                    double precio = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Introduce el stock disponible: ");
                    int stock = scanner.nextInt();
                    scanner.nextLine();

                    try (ObjectOutputStream introducir = new ObjectOutputStream(new FileOutputStream(fichero))) {
                        listaLibros.add(new Libro(titulo, autor, isbn, precio, stock));
                        introducir.writeObject(listaLibros);
                        System.out.println("Libro añadido correctamente");
                    } catch (IOException e) {
                        System.out.println("Error al añadir: " + e.getMessage());
                    }
                    break;

                case 2:
                    System.out.println("LISTADO DE LIBROS ");
                    for (Libro l : listaLibros) {
                        System.out.println("-------------------------------------");
                        System.out.println("Titulo: " + l.getTitulo() + "\nAutor: " + l.getAutor() + "\nISBN: " + l.getIsbn() + "\nPrecio: " + l.getPrecio() + "\nStock: " + l.getStock());
                    }
                    break;

                case 3:
                    System.out.println("CONSULTAR LIBRO");
                    System.out.print("Introduce el ISBN del libro: ");
                    String isbnBuscar = scanner.nextLine();
                    boolean encontrado = false;

                    for (Libro l : listaLibros) {
                        if (l.getIsbn().equals(isbnBuscar)) {
                            System.out.println("-------------------------------------");
                            System.out.println("Título: " + l.getTitulo());
                            System.out.println("Autor: " + l.getAutor());
                            System.out.println("ISBN: " + l.getIsbn());
                            System.out.println("Precio: " + l.getPrecio());
                            System.out.println("Stock: " + l.getStock());
                            System.out.println("-------------------------------------");
                            encontrado = true;
                            break;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Libro con ISBN " + isbnBuscar + " no encontrado");
                        System.out.println("-------------------------------------");
                    }
                    break;
                default:
                    System.out.println("Opción no válida");
                    System.out.println("-------------------------------------");
                    break;
            }
        } while (opcion != 0);
    }
}
