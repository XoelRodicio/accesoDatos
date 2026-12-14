public class Main {
    public static void main(String[] args) throws Exception {
        calificacion(9.5);
        calificacion(8.5);
        calificacion(6.5);
        calificacion(4.5);
        calificacion(-1);
    }
    public static void calificacion(double nota) throws Exception {
        if (nota > 0 && nota < 5) {
            System.out.println("Suspenso");
        } else if (nota >= 5 && nota < 7) {
            System.out.println("Aprobado");
        } else if (nota >= 7 && nota < 9) {
            System.out.println("Notable");
        } else if (nota >= 9 && nota <= 10) {
            System.out.println("Sobresaliente");
        } else {
            System.out.println("Error");
        }
    }
}