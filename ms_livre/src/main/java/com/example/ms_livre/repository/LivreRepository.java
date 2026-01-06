package com.example.ms_livre.repository;

import com.example.ms_livre.entity.Livre;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class LivreRepository {

    private final List<Livre> livres = new ArrayList<>();

    public Livre save(Livre livre) {
        livres.add(livre);
        return livre;
    }

    public List<Livre> findAll() {
        return livres;
    }

    public Optional<Livre> findById(Long id) {
        return livres.stream().filter(m -> m.getId().equals(id)).findFirst();
    }

    public void deleteById(Long id) {
        livres.removeIf(m -> m.getId().equals(id));
    }
}
