package com.example.demo.ms_etudiant.exception;

public class EtudiantNotFoundException extends RuntimeException {
    public EtudiantNotFoundException(Long id) {
        super("Etudiant with id " + id + " not found");
    }
}
