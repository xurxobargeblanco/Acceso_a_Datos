package app;

import controller.PizzaController;
import model.dao.PizzaDAOImpl;
import model.service.*;
import model.util.ConnectionPool;
import view.PizzaView;

import java.sql.SQLException;

public class Pizzeria {
    public static void main(String[] args) {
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
