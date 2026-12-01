package controller;

import model.dto.PizzaResumenDTO;
import model.entity.Pizza;
import model.service.PizzaService;
import model.service.PizzaServiceException;
import view.PizzaView;

import java.math.BigDecimal;
import java.util.List;

public class PizzaController {
    private final PizzaService pizzaService;
    private final PizzaView view;

    public PizzaController(PizzaService pizzaService, PizzaView view) {
        this.pizzaService = pizzaService;
        this.view = view;
    }

    public void iniciar() {
        int opcion;
        do {
            opcion = view.mostrarMenuPrincipal();
            try {
                switch (opcion) {
                    case 1 -> listarPizzas();
                    case 2 -> agregarPizza();
                    case 3 -> modificarPizza();
                    case 4 -> eliminarPizza();
                    case 5 -> buscarPizzas();
                    case 6 -> mostrarResumen();
                    case 0 -> view.mostrarMensaje("Hasta pronto.");
                    default -> view.mostrarMensaje("Opción no válida.");
                }
            } catch (PizzaServiceException e) {
                view.mostrarMensaje("Error: " + e.getMessage());
                e.printStackTrace();
            }
        } while (opcion != 0);
    }

    private void buscarPizzas() {
        int opcion;
        do {
            opcion = view.mostrarMenuSecundario();
            try {
                switch (opcion) {
                    case 1 -> buscarPizzaPorId();
                    case 2 -> buscarPizzaPorNombre();
                    case 0 -> { }
                    default -> view.mostrarMensaje("Opción no válida.");
                }
            } catch (PizzaServiceException e) {
                view.mostrarMensaje("Error: " + e.getMessage());
                e.printStackTrace();
            }
        } while (opcion != 0);
    }


    private void listarPizzas() {
        List<Pizza> pizzas = pizzaService.listarPizzas();
        view.mostrarLista(pizzas);
    }

    private void mostrarResumen() {
        List<PizzaResumenDTO> resumen = pizzaService.listarResumen();
        view.mostrarLista(resumen);
    }

    private void agregarPizza() {
        String nombre = view.leerTexto("Nombre: ");
        String descripcion = view.leerTexto("Descripción: ");
        BigDecimal precio = view.leerBigDecimal("Precio: ");
        boolean disponible = view.leerBoolean("Disponible (true/false): ");
        Pizza pizza = new Pizza(0, nombre, descripcion, precio, disponible);

        boolean exito = pizzaService.crearPizza(pizza);
        if (exito) view.mostrarMensaje("Pizza añadida correctamente.");
        else view.mostrarMensaje("No se pudo añadir la pizza.");
    }

    private void modificarPizza() {
        int id = view.leerEntero("ID de la pizza: ");
        Pizza p = pizzaService.buscarPizza(id);
        if (p == null) {
            view.mostrarMensaje("No existe esa pizza.");
            return;
        }
        p.setNombre(view.leerTexto("Nuevo nombre (" + p.getNombre() + "): ").trim());
        p.setDescripcion(view.leerTexto("Nueva descripción (" + p.getDescripcion() + "): ").trim());
        p.setPrecio(view.leerBigDecimal("Nuevo precio (" + p.getPrecio() + "): "));
        p.setDisponible(view.leerBoolean("Disponible (" + p.isDisponible() + "): "));

        boolean exito = pizzaService.actualizarPizza(p);
        if (exito) view.mostrarMensaje("Pizza actualizada.");
        else view.mostrarMensaje("No se pudo actualizar la pizza.");
    }

    private void eliminarPizza() {
        int id = view.leerEntero("ID de la pizza: ");
        boolean exito = pizzaService.eliminarPizza(id);
        if (exito) view.mostrarMensaje("Pizza eliminada.");
        else view.mostrarMensaje("No se pudo eliminar la pizza.");
    }

    private void buscarPizzaPorId() {
        int id = view.leerEntero("ID de la pizza: ");
        Pizza pizza = pizzaService.buscarPizza(id);
        if (pizza != null) {
            view.mostrarObjeto(pizza);
        } else {
            view.mostrarMensaje("Pizza no encontrada.");
        }
    }

    private void buscarPizzaPorNombre() {
        String nombre = view.leerTexto("Nombre: ").trim();
        List<Pizza> pizzas = pizzaService.buscarPizzasPorNombre(nombre);
        view.mostrarLista(pizzas);
    }

}
