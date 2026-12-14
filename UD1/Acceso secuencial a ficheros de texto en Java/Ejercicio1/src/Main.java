import java.io.File;
import java.io.FileWriter;

public class Main {
    public static void main(String[] args) {
        File ficheiro = new File("Ejercicios/primos.dat");

        try {
            if (ficheiro.createNewFile()) {
                System.out.println("Fichero creado: " + ficheiro.getName());
            } else {
                System.out.println("El fichero ya existe.");
            }

            FileWriter primos = new FileWriter(ficheiro);

            System.out.println("Números primos");

            for (int num = 1; num <= 500; num++) {
                if (numPrimo(num)) {
                    System.out.print(num + " ");
                    primos.write(num +"\n");
                }
            }
            System.out.println();
            primos.close();
            System.out.println("Numeros primos introducidos en el archivo");

        } catch (Exception e) {
            System.out.println("Error con algo: " + e.getMessage());
        }

    }

    public static boolean numPrimo(int numero) {
        if (numero <= 1) {
            return false;
        }

        for (int i = 2; i < numero; i++) {
            if (numero % i == 0) {
                return false;
            }
        }

        return true;
    }

}
