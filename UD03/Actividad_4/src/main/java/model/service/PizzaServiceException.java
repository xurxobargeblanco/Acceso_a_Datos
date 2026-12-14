package model.service;

public class PizzaServiceException extends RuntimeException {

    public PizzaServiceException(String mensaje) {
        super(mensaje);
    }

    public PizzaServiceException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}