package model.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "receta")

public class Receta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String instrucciones;

    private int tiempo;

    public Receta() { }

    public Receta(String instrucciones, int tiempo) {
        this.instrucciones = instrucciones;
        this.tiempo = tiempo;
    }
}
