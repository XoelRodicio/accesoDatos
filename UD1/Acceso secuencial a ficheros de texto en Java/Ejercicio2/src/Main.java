import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            BufferedReader leer = new BufferedReader(new FileReader("Ejercicios/primos.dat"));
            String linea;
            while ((linea = leer.readLine()) != null ) {
                System.out.println(linea);
            }
        } catch (Exception e) {
            System.out.println("Error con algo");
        }
    }
}