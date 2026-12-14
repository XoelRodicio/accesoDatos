package controller;

import model.service.PizzaService;
import model.entity.Pizza;
import view.PizzaView;

import java.sql.SQLException;
import java.util.Scanner;

public class PizzeriaController {
    Scanner scanner = new Scanner(System.in);

    private final PizzaService pizzaService;
    private final Pizza modelo;
    private final PizzaView vista;

    public PizzeriaController(Pizza modelo, PizzaView vista, PizzaService pizzaService) {
        this.modelo = modelo;
        this.vista = vista;
        this.pizzaService = pizzaService;
    }

    public void eliminarPizza() {

        try {
            System.out.println("Eliminar pizza");
            System.out.print("Introduce el ID: ");

            int id = scanner.nextInt();

            boolean eliminada = pizzaService.eliminarPizza(id);

            if (eliminada) {
                System.out.println("Pizza eliminada correctamente");
            } else {
                System.out.println("No existe ninguna pizza con ese ID");
            }

        } catch (SQLException e) {
            System.err.println("Error al eliminar: " + e.getMessage());
        }
    }

    public void actualizarPizza() {
        try {
            Pizza pizzaActualizar = new Pizza(12, "Margarita", "Salsa de tomate y mozzarella", 12.50, true);
            boolean actualizada = pizzaService.actualizarPizza(pizzaActualizar);
            if (actualizada) {
                System.out.println("Pizza actualizada correctamente");
            } else {
                System.out.println("No se pudo actualizar la pizza");
            }
        } catch (SQLException e) {
            System.err.println("Error al actualizar: " + e.getMessage());
        }
    }

    public void guardarPizza() {
        try {
            boolean guardada = pizzaService.guardarPizza(modelo);
            if (guardada) {
                System.out.println("Pizza guardada en la base de datos.");
            } else {
                System.out.println("No se pudo guardar la pizza.");
            }
        } catch (SQLException e) {
            System.err.println("Error al guardar: " + e.getMessage());
        }
    }

    public void obtenerPorId() {
        try {
            boolean encontrada = pizzaService.obtenerPorId(modelo);
            if (encontrada) {
                System.out.println("Pizza encontrada: " + modelo);
            } else {
                System.out.println("No se encontró la pizza");
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar por ID: " + e.getMessage());
        }
    }

    public void listaResumida() {
        try {
            pizzaService.listaResumida(modelo);
        } catch (SQLException e) {
            System.err.println("Error al mostrar la lista resumida: " + e.getMessage());
        }
    }

    public void listarPizzas() {
        try {
            boolean hayPizzas = pizzaService.listarPizzas(modelo);
            if (!hayPizzas) {
                System.out.println("La lista está vacía");
            }
        } catch (SQLException e) {
            System.err.println("Error al listar pizzas: " + e.getMessage());
        }
    }
}
