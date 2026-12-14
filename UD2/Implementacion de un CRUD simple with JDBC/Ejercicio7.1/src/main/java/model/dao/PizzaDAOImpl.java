package model.dao;

import model.entity.Pizza;
import model.util.ConnectionPool;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PizzaDAOImpl implements PizzaDAO {
    Scanner scanner = new Scanner(System.in);

    @Override
    public Pizza obtenerPorId() throws SQLException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce el ID: ");
        int numero = scanner.nextInt();

        String sql = "SELECT id, nombre, descripcion, precio, disponible FROM pizzas WHERE id = ?";
        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
             ps.setInt(1, numero);

             try (ResultSet rs = ps.executeQuery()) {
                 if (rs.next()) {
                     return new Pizza(
                             rs.getInt("id"),
                             rs.getString("nombre"),
                             rs.getString("descripcion"),
                             rs.getDouble("precio"),
                             rs.getBoolean("disponible")
                     );
                 }
             }
        }
        return null;
        }
    @Override
    public List<Pizza> listarTodos() throws SQLException {
        List<Pizza> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, descripcion, precio, disponible FROM pizzas";
        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Pizza pizza = new Pizza(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getDouble("precio"),
                        rs.getBoolean("disponible")
                    );
                    lista.add(pizza);
                }
            return lista;
        }
    }

    @Override
    public void guardar(Pizza pizza) throws SQLException {
        String sql = "INSERT INTO pizzas (nombre, descripcion, precio, disponible) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pizza.getNombre());
            ps.setString(2, pizza.getDescripcion());
            ps.setDouble(3, pizza.getPrecio());
            ps.setBoolean(4, pizza.isDisponible());
            ps.executeUpdate();
        }
    }

    @Override
    public Pizza actualizar(Pizza pizza) throws SQLException {
        String sql = "UPDATE pizzas SET nombre = ?, descripcion = ?, precio = ?, disponible = ? WHERE id = ?";
        System.out.println("Introduce el ID: ");
        int numero = scanner.nextInt();

        try (Connection conn = ConnectionPool.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(5, numero);
            ps.setString(1, pizza.getNombre());
            ps.setString(2, pizza.getDescripcion());
            ps.setDouble(3, pizza.getPrecio());
            ps.setBoolean(4, pizza.isDisponible());
            ps.executeUpdate();
        }
        return pizza;
    }

    @Override
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM pizzas WHERE id = ?";

        try (Connection conn = ConnectionPool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
             ps.setInt(1, id);
             int filas = ps.executeUpdate();
             return filas > 0;
        }
    }
}
