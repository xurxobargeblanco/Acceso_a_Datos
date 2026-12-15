package model.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceException;
import model.dao.PizzaDAO;
import model.dao.PizzaDAOException;
import model.entity.Pizza;
import model.util.EntityManagerUtil;
import org.hibernate.Hibernate;

import java.math.BigDecimal;

public class PizzaServiceImpl implements PizzaService {

    private final PizzaDAO pizzaDAO;

    public PizzaServiceImpl(PizzaDAO pizzaDAO) {
        this.pizzaDAO = pizzaDAO;
    }

    @Override
    public boolean crearPizza(Pizza pizza) {
        validarPizza(pizza);
        validarDetalle(pizza);

        try (EntityManager em = EntityManagerUtil.getEmf().createEntityManager()) {
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();
                boolean resultado = pizzaDAO.insertar(em, pizza);
                tx.commit();
                return resultado;
            } catch (PizzaDAOException | PersistenceException e) {
                if (tx.isActive()) tx.rollback();
                throw new PizzaServiceException("No se ha podido crear la pizza.", e);
            }
        }
    }

    @Override
    public boolean actualizarPizza(Pizza pizza) {
        validarPizza(pizza);

        try (EntityManager em = EntityManagerUtil.getEmf().createEntityManager()) {
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();
                boolean resultado = pizzaDAO.actualizar(em, pizza);
                tx.commit();   // aquí Hibernate lanza el UPDATE (dirty checking)
                return resultado;
            } catch (PizzaDAOException | PersistenceException e) {
                if (tx.isActive()) tx.rollback();
                throw new PizzaServiceException("No se ha podido actualizar la pizza.", e);
            }
        }
    }

    @Override
    public boolean eliminarPizza(int id) {
        try (EntityManager em = EntityManagerUtil.getEmf().createEntityManager()) {
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();
                boolean resultado = pizzaDAO.eliminar(em, id);
                tx.commit();
                return resultado;
            } catch (PizzaDAOException | PersistenceException e) {
                if (tx.isActive()) tx.rollback();
                throw new PizzaServiceException("No se ha podido eliminar la pizza.", e);
            }
        }
    }

    @Override
    public Pizza buscarPizza(int id) {
        // Solo lectura: no hace falta transacción
        try (EntityManager em = EntityManagerUtil.getEmf().createEntityManager()) {
            Pizza pizza = pizzaDAO.obtenerPorId(em,id);
            if (pizza != null && pizza.getDetallePizza() != null) Hibernate.initialize(pizza.getDetallePizza());
            return pizza;
        } catch (PizzaDAOException | PersistenceException e) {
            throw new PizzaServiceException("Error al buscar la pizza.", e);
        }
    }

    private void validarPizza(Pizza pizza) {
        if (pizza.getNombre() == null || pizza.getNombre().trim().isEmpty()) {
            throw new PizzaServiceException("El nombre de la pizza no puede estar vacío.");
        }
        if (pizza.getPrecio() == null || pizza.getPrecio().compareTo(BigDecimal.ZERO) <= 0) {
            throw new PizzaServiceException("El precio debe ser mayor que cero.");
        }
    }

    private void validarDetalle(Pizza pizza){
        if(pizza.getDetallePizza() != null && pizza.getDetallePizza().getCalorias() < 0){
            throw new PizzaServiceException("Las calorías no pueden ser negativas.");
        }
    }
}