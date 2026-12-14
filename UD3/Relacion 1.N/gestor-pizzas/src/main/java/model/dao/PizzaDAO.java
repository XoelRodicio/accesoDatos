package model.dao;

import model.dto.PizzaResumenDTO;
import model.entity.Pizza;
import java.util.List;
import jakarta.persistence.*;

public interface PizzaDAO {
    void insertar(EntityManager em, Pizza pizza) throws PizzaDAOException;
    boolean actualizar(EntityManager em, Pizza pizza) throws PizzaDAOException;
    boolean eliminar(EntityManager em, int id) throws PizzaDAOException;
    Pizza obtenerPorId(EntityManager em, int id) throws PizzaDAOException;
}

