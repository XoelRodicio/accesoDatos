package model.dao;

import model.entity.Pizza;
import jakarta.persistence.*;

public interface PizzaDAO {
    void insertar(EntityManager em, Pizza pizza) throws PizzaDAOException;
    boolean actualizar(EntityManager em, Pizza pizza) throws PizzaDAOException;
    boolean eliminar(EntityManager em, int id) throws PizzaDAOException;
    Pizza obtenerPorId(EntityManager em, int id) throws PizzaDAOException;
}

