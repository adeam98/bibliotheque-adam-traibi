package com.example.ms_livre.service;

import com.example.ms_livre.dto.LivreRequestDTO;
import com.example.ms_livre.entity.Livre;
import com.example.ms_livre.repository.LivreRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LivreService {

    private final LivreRepository repository;

    public LivreService(LivreRepository repository) {
        this.repository = repository;
    }

    public Livre addLivre(LivreRequestDTO dto) {
        Livre livre = new Livre(System.currentTimeMillis(), dto.getName(), dto.getDispo());
        return repository.save(livre);
    }

    public List<Livre> getAllLivres() {
        return repository.findAll();
    }

    public Optional<Livre> getLivreById(Long id) {
        return repository.findById(id);
    }

    public void deleteLivre(Long id) {
        repository.deleteById(id);
    }
}
