package model.service;

import model.entity.Pizza;

import java.sql.SQLException;

public interface PizzaService {

    boolean guardarPizza(Pizza pizza) throws SQLException;
    boolean actualizarPizza(Pizza pizza) throws SQLException;
    boolean listarPizzas(Pizza pizza) throws SQLException;
    boolean eliminarPizza(int id) throws SQLException;
    boolean obtenerPorId(Pizza pizza) throws SQLException;
    boolean listaResumida(Pizza pizza) throws SQLException;
}