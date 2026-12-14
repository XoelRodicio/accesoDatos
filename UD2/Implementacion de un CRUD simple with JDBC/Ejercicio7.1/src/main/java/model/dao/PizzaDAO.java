package model.dao;
import model.entity.Pizza;

import java.sql.SQLException;
import java.util.List;

public interface PizzaDAO {
    Pizza obtenerPorId() throws SQLException;
    List<Pizza> listarTodos() throws SQLException;
    void guardar(Pizza pizza) throws SQLException;
    Pizza actualizar(Pizza pizza) throws SQLException;
    boolean eliminar(int id) throws SQLException;
}
