package model.dao;

import jakarta.persistence.EntityManager;
import model.entity.Pizza;

public interface PizzaDAO {
    boolean insertar(EntityManager em,Pizza pizza) throws PizzaDAOException;
    boolean actualizar(EntityManager em,Pizza pizza) throws PizzaDAOException;
    boolean eliminar(EntityManager em,int id) throws PizzaDAOException;
    Pizza obtenerPorId(EntityManager em,int id) throws PizzaDAOException;
}
