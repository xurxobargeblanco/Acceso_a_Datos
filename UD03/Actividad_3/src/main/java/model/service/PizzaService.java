package model.service;

import model.entity.Pizza;

public interface PizzaService {
    boolean crearPizza(Pizza pizza) throws PizzaServiceException;
    boolean actualizarPizza(Pizza pizza) throws PizzaServiceException;
    boolean eliminarPizza(int id) throws PizzaServiceException;
    Pizza buscarPizza(int id) throws PizzaServiceException;
}
