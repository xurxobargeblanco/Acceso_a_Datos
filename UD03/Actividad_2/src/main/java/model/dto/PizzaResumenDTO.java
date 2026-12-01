package model.dto;

import java.math.BigDecimal;

public class PizzaResumenDTO {
    private String nombre;
    private BigDecimal precio;

    public PizzaResumenDTO(String nombre, BigDecimal precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return nombre + " - " + precio + " €";
    }
}
