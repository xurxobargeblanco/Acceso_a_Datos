package model.dao;

import model.dto.PizzaResumenDTO;
import model.entity.Pizza;
import java.util.List;

public interface PizzaDAO {
    List<Pizza> obtenerTodas() throws PizzaDAOException;
    boolean insertar(Pizza pizza) throws PizzaDAOException;
    boolean actualizar(Pizza pizza) throws PizzaDAOException;
    boolean eliminar(int id) throws PizzaDAOException;
    Pizza obtenerPorId(int id) throws PizzaDAOException;
    List<Pizza> obtenerPorNombre(String nombre) throws PizzaDAOException;
    List<PizzaResumenDTO> obtenerResumen() throws PizzaDAOException;
}
