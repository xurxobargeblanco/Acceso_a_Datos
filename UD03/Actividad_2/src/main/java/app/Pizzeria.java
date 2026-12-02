package app;

import controller.PizzaController;
import model.dao.PizzaDAOImpl;
import model.service.*;
import model.util.EntityManagerUtil;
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
                EntityManagerUtil.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar el pool: " + e.getMessage());
            }
        }
    }
}
