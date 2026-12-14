import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);
        int num;
        System.out.print("Introduce un número entero: ");
        num = teclado.nextInt();
        int multiplo;
        System.out.println("Introduce el multiplo que te quieres saltar: ");
        multiplo = teclado.nextInt();
        do {
            if (num % multiplo != 0) {
                System.out.println("Contador: " + num);
            } else {
                System.out.println("Multiplo!");
            }
            num--;
        } while (num >= 1);
    }
}
