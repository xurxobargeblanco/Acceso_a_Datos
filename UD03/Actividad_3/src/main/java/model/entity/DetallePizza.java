package model.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "detalle_pizzas")
public class DetallePizza {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name= "vegetariana")
    private boolean vegetariana;

    @Column(name = "calorias")
    private int calorias;

    public DetallePizza(){}

    public DetallePizza(boolean vegetariana, int calorias) {
        this.vegetariana = vegetariana;
        this.calorias = calorias;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isVegetariana() {
        return vegetariana;
    }

    public void setVegetariana(boolean vegetariana) {
        this.vegetariana = vegetariana;
    }

    public int getCalorias() {
        return calorias;
    }

    public void setCalorias(int calorias) {
        this.calorias = calorias;
    }

    @Override
    public String toString() {
        return "DetallePizza{" +
                "id=" + id +
                ", vegetariana=" + vegetariana +
                ", calorias=" + calorias +
                '}';
    }
}
