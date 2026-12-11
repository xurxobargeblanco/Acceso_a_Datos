package model.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceException;
import model.entity.Pizza;

import java.sql.*;

public class PizzaDAOImpl implements PizzaDAO {

    @Override
    public boolean insertar(EntityManager em, Pizza pizza) {
        try {
            em.persist(pizza);
            return true;
        } catch (PersistenceException e) {
            throw new PizzaDAOException("Error al insertar la pizza en la base de datos", e);
        }
    }

    @Override
    public Pizza obtenerPorId(EntityManager em,int id) {
        try {
            return em.find(Pizza.class, id);
        } catch (PersistenceException e) {
            throw new PizzaDAOException("Error al obtener la pizza de la base de datos",e);
        }
    }

    @Override
    public boolean actualizar(EntityManager em,Pizza pizza) {
        try {
            Pizza gestionada = em.find(Pizza.class,pizza.getId());
            if (gestionada == null) return false;

            gestionada.setNombre(pizza.getNombre());
            gestionada.setDescripcion(pizza.getDescripcion());
            gestionada.setPrecio(pizza.getPrecio());
            gestionada.setDisponible(pizza.isDisponible());

            return true;
        } catch (PersistenceException e) {
            throw new PizzaDAOException("Error al ctualizar la pizza en la base de datos",e);
        }
    }

    @Override
    public boolean eliminar(EntityManager em, int id) {
        try {
            Pizza pizza = em.find(Pizza.class, id);
            if (pizza == null) return false;
            em.remove(pizza);
            return true;
        } catch (PersistenceException e) {
            throw new PizzaDAOException("Error al eliminar la pizza en la base de datos", e);
        }
    }
}