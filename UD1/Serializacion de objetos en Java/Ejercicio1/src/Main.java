import java.io.*;
import java.util.Scanner;

public class Main {

    static class MiObjectOutputStream extends ObjectOutputStream {
        public MiObjectOutputStream(OutputStream out) throws IOException {
            super(out);
        }
        @Override
        protected void writeStreamHeader() throws IOException {
            reset();
        }

    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        File fichero = new File("Ejercicio1/src/libros.dat");

        try {
            if (fichero.createNewFile()) {
                System.out.println("Fichero creado: " + fichero.getName());
            } else {
                System.out.println("El fichero ya existe.");
            }
        } catch (Exception e) {
            System.out.println("Error al verificar/crear el fichero: " + e.getMessage());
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

                    Libro nuevoLibro = new Libro(titulo, autor, isbn, precio, stock);


                    if (fichero.length() > 0) {
                        try (MiObjectOutputStream introducir2 = new MiObjectOutputStream(new FileOutputStream(fichero, true))) {
                            introducir2.writeObject(nuevoLibro);
                            System.out.println("Libro añadido correctamente");
                        } catch (IOException e) {
                            System.out.println("Error al añadir: " + e.getMessage());
                        }
                    } else {
                        try (ObjectOutputStream introducir = new ObjectOutputStream(new FileOutputStream(fichero))) {
                            introducir.writeObject(nuevoLibro);
                            System.out.println("Libro registrado correctamente");
                        } catch (IOException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                    }
                    break;

                case 2:
                    System.out.println("LISTADO DE LIBROS ");
                    if (fichero.length() == 0) {
                        System.out.println("El fichero está vacío.");
                        break;
                    }
                    try (ObjectInputStream obxecto = new ObjectInputStream(new FileInputStream(fichero))) {
                        while (true) {
                            Libro libro = (Libro) obxecto.readObject();
                            System.out.println("-------------------------------------");
                            System.out.println("Título: " + libro.getTitulo());
                            System.out.println("Autor: " + libro.getAutor());
                            System.out.println("ISBN: " + libro.getIsbn());
                            System.out.println("Precio: " + libro.getPrecio());
                            System.out.println("Stock: " + libro.getStock());
                            System.out.println("-------------------------------------");
                        }
                    } catch (EOFException e) {
                        System.out.println("FIN DE FICHERO");
                        System.out.println("-------------------------------------");
                    }
                    catch (IOException | ClassNotFoundException e) {
                        System.out.println("Error al leer el fichero: " + e.getMessage());
                        e.printStackTrace();
                    }
                    break;

                case 3:
                    System.out.println("CONSULTAR LIBRO");
                    System.out.print("Introduce el ISBN del libro: ");
                    String isbnBuscar = scanner.nextLine();
                    boolean encontrado = false;

                    try (ObjectInputStream obxecto = new ObjectInputStream(new FileInputStream(fichero))) {
                        while (true) {
                            Libro libro = (Libro) obxecto.readObject();
                            if (libro.getIsbn().equals(isbnBuscar)) {
                                System.out.println("-------------------------------------");
                                System.out.println("Título: " + libro.getTitulo());
                                System.out.println("Autor: " + libro.getAutor());
                                System.out.println("ISBN: " + libro.getIsbn());
                                System.out.println("Precio: " + libro.getPrecio());
                                System.out.println("Stock: " + libro.getStock());
                                encontrado = true;
                                break;
                            }
                        }
                    } catch (EOFException e) {
                        System.out.println("FIN DE FICHERO");
                        System.out.println("-------------------------------------");
                    }
                    catch (IOException | ClassNotFoundException e) {
                        System.out.println("Error al leer el fichero consultar: " + e.getMessage());
                    }

                    if (!encontrado) {
                        System.out.println("Libro con ISBN " + isbnBuscar + " no encontrado");
                    }
                    break;

                case 0:
                    System.out.println("Saliendo");
                    break;

                default:
                    System.out.println("Opción no válida");
                    break;
            }
        } while (opcion != 0);
    }
}
