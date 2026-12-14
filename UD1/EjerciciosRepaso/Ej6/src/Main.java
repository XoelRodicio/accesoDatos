public class Main {
    public static void main(String[] args) {
        int n = 10;

        int primero = 0;
        int segundo = 1;

        System.out.println("Los primeros " + n + " números de Fibonacci son:");

        for (int i = 0; i < n; i++) {
            int tercero = primero + segundo;
            System.out.println(tercero);
            primero = segundo;
            segundo = tercero;

        }


    }
}