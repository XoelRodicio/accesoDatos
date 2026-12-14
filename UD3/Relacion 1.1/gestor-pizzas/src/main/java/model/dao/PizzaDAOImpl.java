package model.dao;

import model.entity.Pizza;
import jakarta.persistence.EntityManager;

public class PizzaDAOImpl implements PizzaDAO {

    @Override
    public void insertar(EntityManager em, Pizza pizza) throws PizzaDAOException {
        try {
            em.persist(pizza);
        } catch (Exception e) {
            throw new PizzaDAOException("Error al persistir la pizza en la base de datos", e);
        }
    }

    @Override
    public Pizza obtenerPorId(EntityManager em, int id) throws PizzaDAOException {
        try {
            return em.find(Pizza.class, id);
        } catch (Exception e) {
            throw new PizzaDAOException("Error al buscar la pizza con ID " + id, e);
        }
    }

    @Override
    public boolean actualizar(EntityManager em, Pizza pizza) throws PizzaDAOException {
        try {
            Pizza pizzaActualizar = em.find(Pizza.class, pizza.getId());
            if (pizzaActualizar != null) {
                pizzaActualizar.setNombre(pizza.getNombre());
                pizzaActualizar.setDescripcion(pizza.getDescripcion());
                pizzaActualizar.setPrecio(pizza.getPrecio());
                return true;
            }
            return false;
        } catch (Exception e) {
            throw new PizzaDAOException("Error al actualizar la pizza en la base de datos.", e);
        }
    }

    @Override
    public boolean eliminar(EntityManager em, int id) throws PizzaDAOException {
        try {
            Pizza pizzaEliminar = em.find(Pizza.class, id);
            if (pizzaEliminar != null) {
                em.remove(pizzaEliminar);

                return true;
            }
            return false;
        } catch (Exception e) {
            throw new PizzaDAOException("Error al eliminar la pizza en la base de datos.", e);
        }

    }
}
