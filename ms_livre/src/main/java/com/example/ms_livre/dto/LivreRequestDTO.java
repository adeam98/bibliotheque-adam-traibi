package com.example.ms_livre.dto;

public class LivreRequestDTO {
    private String name;
    private String dispo;

    public LivreRequestDTO() {}

    public LivreRequestDTO(String name, String dispo) {
        this.name = name;
        this.dispo = dispo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDispo() {
        return dispo;
    }

    public void setDispo(String dispo) {
        this.dispo = dispo;
    }
}
