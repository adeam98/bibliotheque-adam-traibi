package com.example.demo.ms_etudiant.service;

import com.example.demo.ms_etudiant.client.LivreFeignEtudiant;
import com.example.demo.ms_etudiant.dto.EtudiantRequestDTO;
import com.example.demo.ms_etudiant.entity.etudiant;
import com.example.demo.ms_etudiant.exception.EtudiantNotFoundException;
import com.example.demo.ms_etudiant.repository.EtudiantRepository;
import org.springframework.stereotype.Service;

import java.util.List;


import com.example.demo.ms_etudiant.dto.LivreDTO;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;


@Service
public class EtudiantService {

    private final EtudiantRepository repository;
    private static RestTemplate restTemplate = null;
    private static LivreFeignEtudiant livreFeignEtudiant = null;


    public EtudiantService(EtudiantRepository repository, RestTemplate restTemplate, LivreFeignEtudiant medcinFeignClient) {
        this.repository = repository;
        EtudiantService.restTemplate = restTemplate;
        this.livreFeignEtudiant = medcinFeignClient;
    }
    public etudiant create(EtudiantRequestDTO dto) {
        etudiant etudiant = new etudiant((long) dto.getId(),dto.getName(),dto.getAge());
        return repository.save(etudiant);
    }
    public List<etudiant> getAllEtudiants(){
        return repository.findAll();
    }
    public etudiant getEtudiantById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EtudiantNotFoundException(id));
    }

    public boolean deleteEtudiant(Long id) {
      return  repository.deleteById(id);
    }

    public static List<LivreDTO> getLivresFromLivreService() {
        String url = "http://localhost:8081/api/livres";

        LivreDTO[] response =
                restTemplate.getForObject(url, LivreDTO[].class);

        assert response != null;
        return Arrays.asList(response);
    }
    public static List<LivreDTO> geLivresForEtudiant() {
        return livreFeignEtudiant.getAllLivres();
    }
}
