import java.io.File;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            // Ejercicio 1
            File directorio = new File("Ejercicios");

            if (directorio.mkdir()) {
                System.out.println("Directorio creado: " + directorio.getName());
            } else {
                System.out.println("El directorio ya existe");
            }

            System.out.println("-------------------------------------");

            // Ejercicio 2
            File ficheiro = new File(directorio, "ejercicio1.txt");

            if (ficheiro.createNewFile()) {
                System.out.println("Fichero creado: " + ficheiro.getName());
            } else {
                System.out.println("El fichero ya existe.");
            }

            System.out.println("-------------------------------------");

            // Ejercicio 3
            System.out.println("Nombre: " + ficheiro.getName());
            System.out.println("Ruta: " + ficheiro.getPath());
            System.out.println("Ruta Absoluta: " + ficheiro.getAbsolutePath());
            System.out.println("Ruta del directorio padre: " + ficheiro.getParent());
            System.out.println("Se puede leer: " + ficheiro.canRead());
            System.out.println("Se puede escribir: " + ficheiro.canWrite());
            System.out.println("Tamaño: " + ficheiro.length() + " bytes");

            System.out.println("-------------------------------------");

            //Ejercicio 4
            File ficheiro2 = new File(directorio, "ejercicio2.txt");

            if (ficheiro2.createNewFile()) {
                System.out.println("Fichero creado: " + ficheiro2.getName());
            } else {
                System.out.println("El fichero ya existe.");
            }

            System.out.println("-------------------------------------");

            //Ejercicio 5
            File subdirectorio = new File(directorio, "subdir");

            if (subdirectorio.mkdir()) {
                System.out.println("subdirectorio creado: " + subdirectorio.getName());
            } else {
                System.out.println("El directorio ya existe");
            }

            File subficheiro = new File(subdirectorio, "subejemplo.txt");

            if (subficheiro.createNewFile()) {
                System.out.println("Subfichero creado: " + subficheiro.getName());
            } else {
                System.out.println("El subfichero ya existe");
            }

            System.out.println("-------------------------------------");

            //Ejercicio 6
            File subficheiroNuevoNombre = new File (subdirectorio, "subejemplo_copia.txt");
            System.out.println("Se creó el nuevo fichero: " + "'" + subficheiroNuevoNombre.getName() + "'" + " en: " + subficheiroNuevoNombre.getPath());
            boolean renombre = subficheiro.renameTo(subficheiroNuevoNombre);
            if(renombre) {
                System.out.println("Se cambio el nombre del fichero " + "'" +  subficheiro.getName() + "'" + "a: " + subficheiroNuevoNombre.getName());
            } else {
                System.out.println("No se pudo renombrar el fichero");
            }

            System.out.println("-------------------------------------");

            //Ejercicio 7
            int contador = 1;
            do {
                File pdf = new File (directorio, "Ej" + contador + ".pdf");
                if(pdf.createNewFile()) {
                    System.out.println("Fichero " + contador + " creado");
                } else {
                    System.out.println("El fichero ya existe");
                }
                contador++;
            } while (contador <= 5);

            System.out.println("-------------------------------------");

            //Ejercicio 8
            String[] listado = directorio.list();
            for (String lista : listado) {
                File listadoTemp = new File(directorio, lista);
                if (listadoTemp.isDirectory()) {
                    System.out.println("Directorio: " + listadoTemp.getName());
                } else {
                    System.out.println("Archivo: " + listadoTemp.getName());
                }
            }

            System.out.println("-------------------------------------");

            //Ejercicio 9
            File[] listadoFiles = directorio.listFiles();

            for (File f : listadoFiles) {
                if (f.isFile() && f.getName().endsWith(".pdf")) {
                    System.out.println(f.getName());
                }
            }
            System.out.println("-------------------------------------");

            //Ejercicio 10
            if (ficheiro.delete()) {
                System.out.println("Archivo eliminado correctamente");
            } else {
                System.out.println("No se ha podido eliminar el archivo");
            }

            System.out.println("-------------------------------------");

            //Ejercicio 11
            String[] listado3 = directorio.list();
            for (String lista: listado3) {
                File listadoTemp = new File (directorio, lista);
                if(listadoTemp.isDirectory()) {
                    System.out.println("Directorio: " + listadoTemp.getName());
                } else {
                    System.out.println("Archivo: " + listadoTemp.getName());
                }
            }

            System.out.println("-------------------------------------");

            //Ejercicio 12
            if (ficheiro.delete()) {
                System.out.println("Archivo eliminado correctamente");
            } else {
                System.out.println("El archivo no existe, no se puede borrar");
            }

            System.out.println("-------------------------------------");

            //Ejercicio 13
            System.out.println("El fichero fue modificado el: " + new java.util.Date(ficheiro2.lastModified()));

            System.out.println("-------------------------------------");

            //Ejercicio 14
            File subficheroRenombre = new File (directorio, "ejercicioFinal.txt");
            boolean renombrar = ficheiro2.renameTo(subficheroRenombre);
            if (renombrar) {
                System.out.println("El fichero cambió de nombre correctamente");
            } else {
                System.out.println("No se pudo cambiar el nombre del fichero");
            }

            System.out.println("-------------------------------------");

            //Ejercicio 15
            File ficheroOrigen = subficheroRenombre;

            try {
                org.apache.commons.io.FileUtils.copyFileToDirectory(ficheroOrigen, subdirectorio);
                
                File ficheroCopia = new File(subdirectorio, ficheroOrigen.getName());
                if (ficheroCopia.exists()) {
                    System.out.println("Copia realizada correctamente.");
                    System.out.println("El archivo ahora existe en: " + ficheroCopia.getPath());
                } else {
                    System.out.println("El archivo no se encuentra en el destino.");
                }
            } catch (IOException e) {
                System.out.println("Error al copiar el fichero con FileUtils: " + e.getMessage());
            }

            System.out.println("-------------------------------------");


        } catch(IOException e){
                System.out.println("Error al crear el directorio");
            }
        }
}

