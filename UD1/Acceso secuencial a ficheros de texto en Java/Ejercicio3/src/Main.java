import java.io.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        File ficheiro = new File("Ejercicio3/archivo1.txt");

        try {
            if (ficheiro.createNewFile()) {
                System.out.println("Fichero creado: " + ficheiro.getName());
            } else {
                System.out.println("El fichero ya existe.");
            }
        } catch (Exception e) {
            System.out.println("Error con algo");
        }

        File ficheiro2 = new File("Ejercicio3/archivo2.txt");

        try {
            if (ficheiro2.createNewFile()) {
                System.out.println("Fichero creado: " + ficheiro2.getName());
            } else {
                System.out.println("El fichero ya existe.");
            }
        } catch (Exception e) {
            System.out.println("Error con algo");
        }

        File ficheiro3 = new File("Ejercicio3/archivo3.txt");

        try {
            if (ficheiro3.createNewFile()) {
                System.out.println("Fichero creado: " + ficheiro.getName());
            } else {
                System.out.println("El fichero ya existe.");
            }
        } catch (Exception e) {
            System.out.println("Error con algo");
        }

        try {
            FileWriter escribir = new FileWriter(ficheiro);
            FileWriter escribir2 = new FileWriter(ficheiro2);
            escribir.write("""
                    Línea A de Fichero 1
                    Línea B de Fichero 1
                    Línea C de Fichero 1
                    Línea D de Fichero 1
                    """);
            escribir2.write("""
                    Línea 1 de Fichero 2
                    Línea 2 de Fichero 2
                    Línea 3 de Fichero 2
                    """);
            escribir.close();
            escribir2.close();

            System.out.println("Se ha escrito correctamente");

        } catch (Exception e) {
            System.out.println("Error con algo");
        }

        try {
            FileWriter escribir3 = new FileWriter(ficheiro3);

            BufferedReader leer1 = new BufferedReader(new FileReader("Ejercicio3/archivo1.txt"));
            String linea;
            while ((linea = leer1.readLine()) != null) {
                escribir3.write(linea + "\n");
            }

            BufferedReader leer2 = new BufferedReader(new FileReader("Ejercicio3/archivo2.txt"));
            while ((linea = leer2.readLine()) != null) {
                escribir3.write(linea + "\n");
            }

            escribir3.close();

        } catch (Exception e) {
            System.out.println("Error con algo");
        }

    }
}