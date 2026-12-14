package app;

import controller.PizzeriaController;
import model.dao.PizzaDAO;
import model.dao.PizzaDAOImpl;
import model.entity.Pizza;
import model.service.PizzaService;
import model.service.PizzaServiceImpl;
import view.PizzaView;

import java.util.Scanner;

public class Pizzeria {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("MENU");
        Pizza modelo = null;
        PizzaView vista = new PizzaView();
        PizzaService pizzaService = new PizzaServiceImpl();
        PizzeriaController controlador = new PizzeriaController(modelo, vista, pizzaService);
        int opcion = 0;

        do {
            System.out.println("\n--- MENÚ DE GESTIÓN DE PIZZAS ---");
            System.out.println("1. Listar todas las pizzas");
            System.out.println("2. Guardar nueva pizza");
            System.out.println("3. Actualizar pizza");
            System.out.println("4. Eliminar pizza");
            System.out.println("5. Buscar pizza por ID");
            System.out.println("6. Ver lista resumida");
            System.out.println("7. Salir");
            System.out.print("Elige una opción: ");

            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    controlador.listarPizzas();
                    break;
                case 2:
                    controlador.guardarPizza();
                    break;
                case 3:
                    controlador.actualizarPizza();
                    break;
                case 4:
                    controlador.eliminarPizza();
                    break;
                case 5:
                    controlador.obtenerPorId();
                    break;
                case 6:
                    controlador.listaResumida();
                    break;
                case 7:
                    System.out.println("Saliendo de la aplicación");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Opción no válida");
                    break;
            }
        } while (opcion != 7);

    }
}
