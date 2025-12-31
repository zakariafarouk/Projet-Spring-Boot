package com.example.school.services;

import com.example.school.entities.Filiere;
import com.example.school.repositories.FiliereRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FiliereService {

    @Autowired
    private FiliereRepository filiereRepository;

    // Sauvegarder une filière
    public Filiere save(Filiere filiere) {
        return filiereRepository.save(filiere);
    }

    // Lister toutes les filières
    public List<Filiere> findAll() {
        return filiereRepository.findAll();
    }

    // Trouver une filière par ID
    public Filiere findById(Long id) {
        return filiereRepository.findById(id).orElse(null);
    }

    // Supprimer une filière
    public void delete(Long id) {
        filiereRepository.deleteById(id);
    }
}
