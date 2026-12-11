package controller;

import model.service.PizzaService;
import model.service.PizzaServiceException;
import view.PizzaView;
import model.entity.Pizza;

public class PizzaController {

    private final PizzaService service;
    private final PizzaView view;

    public PizzaController(PizzaService service, PizzaView view) {
        this.service = service;
        this.view = view;
    }

    public void iniciar() {
        int opcion;
        do {
            opcion = view.mostrarMenuPrincipal();
            try {
                switch (opcion) {
                    case 1 -> anadirPizza();
                    case 2 -> modificarPizza();
                    case 3 -> eliminarPizza();
                    case 4 -> buscarPizza();
                    case 0 -> view.mostrarMensaje("Saliendo de la aplicación...");
                    default -> view.mostrarMensaje("Opción no válida.");
                }
            } catch (PizzaServiceException e) {
                view.mostrarMensaje("Error: " + e.getMessage());
            }
        } while (opcion != 0);
    }

    private void anadirPizza() {
        Pizza pizza = pedirDatosPizza();
        service.crearPizza(pizza);
        view.mostrarMensaje("Pizza añadida correctamente.");
    }

    private void modificarPizza() {
        int id = view.leerEntero("Id de la pizza a modificar: ");
        Pizza pizza = pedirDatosPizza();
        pizza.setId(id);

        if (service.actualizarPizza(pizza)) {
            view.mostrarMensaje("Pizza actualizada correctamente.");
        } else {
            view.mostrarMensaje("No existe ninguna pizza con id " + id + ".");
        }
    }

    private void eliminarPizza() {
        int id = view.leerEntero("Id de la pizza a eliminar: ");

        if (service.eliminarPizza(id)) {
            view.mostrarMensaje("Pizza eliminada correctamente.");
        } else {
            view.mostrarMensaje("No existe ninguna pizza con id " + id + ".");
        }
    }

    private void buscarPizza() {
        int id = view.leerEntero("Id de la pizza a buscar: ");
        Pizza pizza = service.buscarPizza(id);

        if (pizza != null) {
            view.mostrarObjeto(pizza);
        } else {
            view.mostrarMensaje("No existe ninguna pizza con id " + id + ".");
        }
    }

    private Pizza pedirDatosPizza() {
        Pizza pizza = new Pizza();
        pizza.setNombre(view.leerTexto("Nombre: "));
        pizza.setDescripcion(view.leerTexto("Descripción: "));
        pizza.setPrecio(view.leerBigDecimal("Precio: "));
        pizza.setDisponible(view.leerBoolean("¿Disponible? (true/false): "));
        return pizza;
    }
}
