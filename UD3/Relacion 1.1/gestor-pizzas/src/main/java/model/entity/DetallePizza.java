package model.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "detalles_pizza")
public class DetallePizza {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private boolean vegetariana;

    @Column(nullable = false)
    private int calorias;
;

    public DetallePizza() {
    }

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

    public double getCalorias() {
        return calorias;
    }

    public void setCalorias(int calorias) {
        this.calorias = calorias;
    }

    public boolean isVegetariana() {
        return vegetariana;
    }

    public void setVegetariana(boolean vegetariana) {
        this.vegetariana = vegetariana;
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

