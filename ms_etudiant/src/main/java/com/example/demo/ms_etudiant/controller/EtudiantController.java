package com.example.demo.ms_etudiant.controller;

import com.example.demo.ms_etudiant.dto.EtudiantRequestDTO;
import com.example.demo.ms_etudiant.dto.LivreDTO;
import com.example.demo.ms_etudiant.entity.etudiant;
import com.example.demo.ms_etudiant.service.EtudiantService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/etudiant")
public class EtudiantController {

    private final EtudiantService service;

    public EtudiantController(EtudiantService service) {
        this.service = service;
    }

    @PostMapping
    public etudiant AddEtudiant(@Valid @RequestBody EtudiantRequestDTO dto)
    {
        return service.create(dto);
    }
    @GetMapping
    public List<etudiant> etudiant()
    {
        return service.getAllEtudiants();
    }
    @GetMapping("/{id}")
    public Optional<etudiant> GetById(@PathVariable Long id) {
      return Optional.ofNullable(service.getEtudiantById(id));
    }
    @DeleteMapping("/{id}")
    public boolean deleteById(@PathVariable long id)
    {
        return service.deleteEtudiant(id);
    }
    @GetMapping("/get/livres")
    public List<LivreDTO> livres() {
        return EtudiantService.getLivresFromLivreService();
    }
    @GetMapping("/livres")
    public List<LivreDTO> getLivres() {
        return EtudiantService.geLivresForEtudiant();
    }

}
