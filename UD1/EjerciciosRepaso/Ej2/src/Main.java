import java.util.Scanner;
public class Main {
    public static void main(String[] args) throws Exception {


        Scanner teclado = new Scanner(System.in);
        int num1;
        System.out.print("Introduce un número entero: ");
        num1 = teclado.nextInt();

        int num2;
        System.out.print("Introduce otro número entero: ");
        num2 = teclado.nextInt();

        int num3;
        System.out.print("Introduce otro número entero: ");
        num3 = teclado.nextInt();

        if (num1 > num2 && num1 > num3) {
            System.out.println("El numero mayor es: " + num1);
        } else if (num2 > num1 && num2 > num3) {
            System.out.println("El numero mayor es: " + num2);
        } else {
            System.out.println("El numero mayor es: " + num3);
        }
    }
}
