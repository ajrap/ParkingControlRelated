package com.api.parkingcontrolrelated.models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "TB_BUILD")
public class Build implements Serializable {


    private static final Long serialVersionUID = 1L;

    public List<Spot> getSpotList() {
        return spotList;
    }

    public void setSpotList(List<Spot> spotList) {
        this.spotList = spotList;
    }

    public Build() {
    }

    public Build(UUID id, String nome, String endereco, List<Spot> spotList) {
        this.id = id;
        this.nome = nome;
        this.endereco = endereco;
        this.spotList = spotList;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(nullable = false, unique = false, length = 130)
    private String nome;

    @Column(nullable = false, unique = false, length = 300)
    private String endereco;

    @OneToMany(mappedBy = "build", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JsonManagedReference
    private List<Spot> spotList;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public List<Spot> getParkingSpotModelList() {
        return spotList;
    }

    public void setParkingSpotModelList(List<Spot> spotList) {
        this.spotList = spotList;
    }
}
