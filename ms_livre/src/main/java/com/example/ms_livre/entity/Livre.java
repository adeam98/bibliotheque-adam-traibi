package com.example.ms_livre.entity;

public class Livre {
    private Long id;
    private String name;
    private String dispo;

    public Livre() {}

    public Livre(Long id, String name, String dispo) {
        this.id = id;
        this.name = name;
        this.dispo = dispo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getdispo() {
        return dispo;
    }

    public void setDispo(String dispo) {
        this.dispo = dispo;
    }
}
