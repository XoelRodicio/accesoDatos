package app;

import controller.PizzaController;
import model.dao.PizzaDAOImpl;
import model.service.*;
import model.util.ConnectionPool;
import org.slf4j.bridge.SLF4JBridgeHandler;
import view.PizzaView;
import jakarta.persistence.*;

import java.sql.SQLException;

public class Pizzeria {
    public static void main(String[] args) {
        SLF4JBridgeHandler.removeHandlersForRootLogger();
        SLF4JBridgeHandler.install();
        try {
            PizzaService service = new PizzaServiceImpl(new PizzaDAOImpl());
            PizzaView view = new PizzaView();
            PizzaController controller = new PizzaController(service, view);
            controller.iniciar();
        } finally {
            try {
                ConnectionPool.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar el pool: " + e.getMessage());
            }
        }
    }
}
