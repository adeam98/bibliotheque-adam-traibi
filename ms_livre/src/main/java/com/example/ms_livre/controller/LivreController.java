package com.example.ms_livre.controller;

import com.example.ms_livre.dto.LivreRequestDTO;
import com.example.ms_livre.entity.Livre;
import com.example.ms_livre.service.LivreService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/livres")
public class LivreController {

    private final LivreService service;

    public LivreController(LivreService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Livre> createLivre(@RequestBody LivreRequestDTO dto) {
        Livre livre = service.addLivre(dto);
        return new ResponseEntity<>(livre, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Livre>> getAllLivres() {
        return new ResponseEntity<>(service.getAllLivres(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Livre> getLivreById(@PathVariable Long id) {
        return service.getLivreById(id)
                .map(m -> new ResponseEntity<>(m, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLivre(@PathVariable Long id) {
        service.deleteLivre(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
