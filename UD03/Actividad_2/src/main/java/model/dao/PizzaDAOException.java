package model.dao;

public class PizzaDAOException extends RuntimeException {

    public PizzaDAOException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}