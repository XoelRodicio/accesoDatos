package model.service;

import model.dao.PizzaDAO;
import model.dao.PizzaDAOImpl;
import model.entity.Pizza;
import java.sql.SQLException;
import java.util.List;

public class PizzaServiceImpl implements PizzaService {

    private final PizzaDAO pizzaDAO;

    public PizzaServiceImpl() {
        this.pizzaDAO = new PizzaDAOImpl();
    }

    @Override
    public boolean guardarPizza(Pizza pizza) throws SQLException {
        if (pizza == null) {
            return false;
        }
        if (pizza.getNombre() == null || pizza.getNombre().isBlank()) {
            return false;
        }
        if (pizza.getDescripcion() == null || pizza.getDescripcion().isBlank()) {
            return false;
        }
        if (pizza.getPrecio() <= 0) {
            return false;
        }
        if (!pizza.isDisponible()) {
            return false;
        }

        pizzaDAO.guardar(pizza);
        return true;
    }

    @Override
    public boolean actualizarPizza(Pizza pizza) throws SQLException {
        return false;
    }

    @Override
    public boolean listarPizzas(Pizza pizza) throws SQLException {
            List<Pizza> lista = pizzaDAO.listarTodos();
            if (lista.isEmpty()) {
                return false;
            }
            for (Pizza p : lista) {
                System.out.println(p);
            }
            return true;
        }

    @Override
    public boolean eliminarPizza(int id) throws SQLException {
        return pizzaDAO.eliminar(id);
    }

    @Override
    public boolean obtenerPorId(Pizza pizza) throws SQLException {
        return false;
    }

    @Override
    public boolean listaResumida(Pizza pizza) throws SQLException {
        return false;
    }

}

