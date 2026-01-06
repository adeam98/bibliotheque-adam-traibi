package com.example.demo.ms_etudiant.repository;

import com.example.demo.ms_etudiant.entity.etudiant;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class EtudiantRepository {

    private final List<etudiant> etudiants = new ArrayList<>();
   static private long nextId = 1;

    public etudiant save(etudiant etudiant) {
        if (etudiant.getId() == null) {
            etudiant.setId(nextId++);
        } else {

            deleteById(etudiant.getId());
        }
        etudiants.add(etudiant);
        return etudiant;
    }

    public List<etudiant> findAll() {
        return new ArrayList<>(etudiants);
    }

    public Optional<etudiant> findById(Long id) {
        return etudiants.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }

    public boolean deleteById(Long id) {
      return etudiants.removeIf(c -> c.getId().equals(id));
    }
}
