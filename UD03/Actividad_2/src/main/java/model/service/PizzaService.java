package model.service;

import model.dto.PizzaResumenDTO;
import model.entity.Pizza;

import java.util.List;

public interface PizzaService {
    // List<Pizza> listarPizzas() throws PizzaServiceException;
    boolean crearPizza(Pizza pizza) throws PizzaServiceException;
    boolean actualizarPizza(Pizza pizza) throws PizzaServiceException;
    boolean eliminarPizza(int id) throws PizzaServiceException;
    Pizza buscarPizza(int id) throws PizzaServiceException;
    // List<Pizza> buscarPizzasPorNombre(String nombre) throws PizzaServiceException;
    // List<PizzaResumenDTO> listarResumen() throws PizzaServiceException;
}
