package com.example.school.services;

import com.example.school.entities.DossierAdministratif;
import com.example.school.repositories.DossierAdministratifRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DossierAdministratifService {

    @Autowired
    private DossierAdministratifRepository dossierRepository;

    // Trouver un dossier par ID
    public DossierAdministratif findById(Long id) {
        return dossierRepository.findById(id).orElse(null);
    }

    // Lister tous les dossiers
    public List<DossierAdministratif> findAll() {
        return dossierRepository.findAll();
    }
}
