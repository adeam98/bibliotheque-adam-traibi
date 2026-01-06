package com.example.demo.ms_etudiant.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class EtudiantRequestDTO {

    private int id;
    @NotBlank(message = "Name is required")
    private String name;

    @Min(value = 1, message = "Age must be positive")
    private int age;


    // getters & setters
    public String getName() {
        return name;
    }
   public int getId()
   {
       return id;
   }
    public int getAge() {
        return age;
    }

    public void setId(int id)
    {
        this.id=id;
    }
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
