package model.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import model.dao.PizzaDAO;
import model.dao.PizzaDAOException;
import model.entity.Pizza;
import model.util.EntityManagerUtil;

import java.math.BigDecimal;

public class PizzaServiceImpl implements PizzaService {

    private final PizzaDAO pizzaDAO;

    public PizzaServiceImpl(PizzaDAO pizzaDAO) {
        this.pizzaDAO = pizzaDAO;
    }

    @Override
    public boolean crearPizza(Pizza pizza) throws PizzaServiceException {
        validarPizza(pizza);
        EntityManager em = EntityManagerUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            pizzaDAO.insertar(em, pizza);
            tx.commit();
            return true;
        } catch (PizzaDAOException e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw new PizzaServiceException("No se ha podido crear la pizza.", e);
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw new PizzaServiceException("Error inesperado al crear la pizza.", e);
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    @Override
    public boolean actualizarPizza(Pizza pizza) throws PizzaServiceException {
        validarPizza(pizza);
        EntityManager em = EntityManagerUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            boolean actualizada = pizzaDAO.actualizar(em, pizza);
            tx.commit();
            return actualizada;
        } catch (PizzaDAOException e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw new PizzaServiceException("No se ha podido actualizar la pizza.", e);
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw new PizzaServiceException("Error inesperado al actualizar la pizza.", e);
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    @Override
    public boolean eliminarPizza(int id) throws PizzaServiceException {
        EntityManager em = EntityManagerUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            boolean eliminada = pizzaDAO.eliminar(em, id);
            tx.commit();
            return eliminada;
        } catch (PizzaDAOException e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw new PizzaServiceException("No se ha podido eliminar la pizza.", e);
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw new PizzaServiceException("Error inesperado al eliminar la pizza.", e);
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    @Override
    public Pizza buscarPizza(int id) throws PizzaServiceException {
        EntityManager em = EntityManagerUtil.getEntityManager();
        try {
            Pizza pizza = pizzaDAO.obtenerPorId(em, id);
            if (pizza != null && pizza.getDetalle() != null) {
                pizza.getDetalle().getCalorias();
            }
            return pizza;
        } catch (PizzaDAOException e) {
            throw new PizzaServiceException("Error al buscar la pizza.", e);
        } catch (Exception e) {
            e.printStackTrace();
            throw new PizzaServiceException("Error inesperado al buscar la pizza.", e);
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
        }
    }

    private void validarPizza(Pizza pizza) throws PizzaServiceException {
        if (pizza == null) {
            throw new PizzaServiceException("La pizza no puede ser nula.");
        }
        if (pizza.getNombre() == null || pizza.getNombre().trim().isEmpty()) {
            throw new PizzaServiceException("El nombre de la pizza no puede estar vacío.");
        }
        if (pizza.getPrecio() == null || pizza.getPrecio().compareTo(BigDecimal.ZERO) <= 0) {
            throw new PizzaServiceException("El precio debe ser mayor que cero.");
        }
    }
}
