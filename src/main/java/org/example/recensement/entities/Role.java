package org.example.recensement.entities;

import jakarta.persistence.*;

@Entity
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String libelle; // ADMIN, AGENT, USER

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getLibelle() {

        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }
}