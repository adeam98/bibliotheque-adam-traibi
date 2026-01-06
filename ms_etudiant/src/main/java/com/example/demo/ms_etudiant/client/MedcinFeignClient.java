package com.example.demo.ms_etudiant.client;

import com.example.demo.ms_etudiant.dto.LivreDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;


import java.util.List;

@FeignEtudiant(
        name = "ms-livre",
        url = "http://localhost:8081"
)
public interface LivreFeignEtudiant {

    @GetMapping("/livres")
    List<LivreDTO> getAllLivres();
}

