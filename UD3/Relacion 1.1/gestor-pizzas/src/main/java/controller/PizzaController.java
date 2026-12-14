package controller;

import model.entity.DetallePizza;
import model.entity.Pizza;
import model.service.PizzaService;
import model.service.PizzaServiceException;
import model.util.EntityManagerUtil;
import view.PizzaView;

import java.math.BigDecimal;

public class PizzaController {
    private final PizzaService pizzaService;
    private final PizzaView view;

    public PizzaController(PizzaService pizzaService, PizzaView view) {
        this.pizzaService = pizzaService;
        this.view = view;
    }

    public void iniciar() {
        int opcion;
        do {
            opcion = view.mostrarMenuPrincipal();
            try {
                switch (opcion) {
                    case 2 -> agregarPizza();
                    case 3 -> modificarPizza();
                    case 4 -> eliminarPizza();
                    case 5 -> buscarPizzaPorId();
                    case 0 -> { }
                    default -> view.mostrarMensaje("Opción no válida.");
                }
            } catch (PizzaServiceException e) {
                view.mostrarMensaje("Error: " + e.getMessage());
            }
        } while (opcion != 0);
    }

    private void agregarPizza() throws PizzaServiceException {
        String nombre = view.leerTexto("Nombre: ");
        String descripcion = view.leerTexto("Descripción: ");
        BigDecimal precio = view.leerBigDecimal("Precio: ");
        boolean disponible = view.leerBoolean("Disponible (true/false): ");

        Pizza pizza = new Pizza(0, nombre, descripcion, precio, disponible);

        boolean anhadirDetalles = view.leerBoolean("Quieres añadir detalles de la pizza? (true/false): ");
        if (anhadirDetalles) {
            boolean vegetariana = view.leerBoolean("Es vegetariana? (true/false): ");
            int calorias = view.leerEntero("Cuantas calorias tiene?: ");
            DetallePizza detalle = new DetallePizza(vegetariana, calorias);
            pizza.setDetalle(detalle);
        }

        boolean exito = pizzaService.crearPizza(pizza);
        if (exito) {
            view.mostrarMensaje("Pizza añadida correctamente.");
        } else {
            view.mostrarMensaje("No se pudo añadir la pizza.");
        }
    }

    private void modificarPizza() throws PizzaServiceException {
        int id = view.leerEntero("ID de la pizza: ");
        Pizza p = pizzaService.buscarPizza(id);
        if (p == null) {
            view.mostrarMensaje("No existe esa pizza.");
            return;
        }
        p.setNombre(view.leerTexto("Nuevo nombre (" + p.getNombre() + "): ").trim());
        p.setDescripcion(view.leerTexto("Nueva descripción (" + p.getDescripcion() + "): ").trim());
        p.setPrecio(view.leerBigDecimal("Nuevo precio (" + p.getPrecio() + "): "));
        p.setDisponible(view.leerBoolean("Disponible (" + p.isDisponible() + "): "));

        boolean exito = pizzaService.actualizarPizza(p);
        if (exito) {
            view.mostrarMensaje("Pizza actualizada.");
        } else {
            view.mostrarMensaje("No se pudo actualizar la pizza.");
        }
    }

    private void eliminarPizza() throws PizzaServiceException {
        int id = view.leerEntero("ID de la pizza: ");
        boolean exito = pizzaService.eliminarPizza(id);
        if (exito) {
            view.mostrarMensaje("Pizza eliminada.");
        } else {
            view.mostrarMensaje("No se pudo eliminar la pizza (ID no encontrado).");
        }
    }

    private void buscarPizzaPorId() throws PizzaServiceException {
        int id = view.leerEntero("ID de la pizza: ");
        Pizza pizza = pizzaService.buscarPizza(id);
        if (pizza != null) {
            view.mostrarObjeto(pizza);
            if (pizza.getDetalle() != null) {
                view.mostrarObjeto(pizza.getDetalle());
            } else {
                System.out.println("Esta pizza no tiene detalles");
            }
        } else {
            view.mostrarMensaje("Pizza no encontrada.");
        }
    }
}
