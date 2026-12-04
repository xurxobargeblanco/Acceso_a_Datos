package model.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceException;
import model.dao.PizzaDAO;
import model.dao.PizzaDAOException;
import model.dto.PizzaResumenDTO;
import model.entity.Pizza;
import model.util.EntityManagerUtil;

import java.math.BigDecimal;
import java.util.List;

public class PizzaServiceImpl implements PizzaService {
    private final PizzaDAO pizzaDAO;

    public PizzaServiceImpl(PizzaDAO pizzaDAO) {
        this.pizzaDAO = pizzaDAO;
    }

    @Override
    public boolean crearPizza(Pizza pizza) {
        validarPizza(pizza);
        try (EntityManager em = EntityManagerUtil.getEmf().createEntityManager()){
            EntityTransaction tx = em.getTransaction();
            try{
                tx.begin();

                tx.commit();
            } catch (PizzaDAOException | PersistenceException e) {
                if(tx.isActive()) tx.rollback();
                throw new PizzaServiceException("No se ha podido crear la pizza");
            }
        }
    }

    @Override
    public boolean actualizarPizza(Pizza pizza) {
        validarPizza(pizza);
        try {
            return pizzaDAO.actualizar(pizza);
        } catch (PizzaDAOException e) {
            throw new PizzaServiceException("No se ha podido actualizar la pizza.", e);
        }
    }

    @Override
    public List<Pizza> listarPizzas() {
        try {
            return pizzaDAO.obtenerTodas();
        } catch (PizzaDAOException e) {
            throw new PizzaServiceException("Error al listar las pizzas.", e);
        }
    }

    @Override
    public List<PizzaResumenDTO> listarResumen() {
        try {
            return pizzaDAO.obtenerResumen();
        } catch (PizzaDAOException e) {
            throw new PizzaServiceException("Error al obtener el resumen de pizzas.", e);
        }
    }

    @Override
    public Pizza buscarPizza(int id) {
        try {
            return pizzaDAO.obtenerPorId(id);
        } catch (PizzaDAOException e) {
            throw new PizzaServiceException("Error al buscar la pizza.", e);
        }
    }

    @Override
    public List<Pizza> buscarPizzasPorNombre(String nombre) {
        try {
            return pizzaDAO.obtenerPorNombre(nombre);
        } catch (PizzaDAOException e) {
            throw new PizzaServiceException("Error al buscar pizzas por nombre.", e);
        }
    }

    @Override
    public boolean eliminarPizza(int id) {
        try {
            return pizzaDAO.eliminar(id);
        } catch (PizzaDAOException e) {
            throw new PizzaServiceException("No se ha podido eliminar la pizza.", e);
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
}