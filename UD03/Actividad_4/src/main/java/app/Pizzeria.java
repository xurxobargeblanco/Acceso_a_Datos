package app;

import controller.PizzaController;
import model.dao.PizzaDAOImpl;
import model.service.*;
import model.util.EntityManagerUtil;
import view.PizzaView;

public class Pizzeria {
    public static void main(String[] args) {
        try {
            PizzaService service = new PizzaServiceImpl(new PizzaDAOImpl());
            PizzaView view = new PizzaView();
            PizzaController controller = new PizzaController(service, view);
            controller.iniciar();
        } finally {
            EntityManagerUtil.close();
        }
    }
}
