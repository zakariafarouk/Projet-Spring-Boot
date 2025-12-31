package com.example.school.services;

import com.example.school.entities.Cours;
import com.example.school.entities.Filiere;
import com.example.school.repositories.CoursRepository;
import com.example.school.repositories.FiliereRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoursService {

    @Autowired
    private CoursRepository coursRepository;

    @Autowired
    private FiliereRepository filiereRepository;

    // Sauvegarder un cours et le rattacher à une filière
    public Cours save(Cours cours, Long filiereId) {
        Filiere filiere = filiereRepository.findById(filiereId)
                .orElseThrow(() -> new RuntimeException("Filière introuvable"));

        cours.setFiliere(filiere);
        return coursRepository.save(cours);
    }

    // Lister tous les cours
    public List<Cours> findAll() {
        return coursRepository.findAll();
    }

    // Trouver un cours par ID
    public Cours findById(Long id) {
        return coursRepository.findById(id).orElse(null);
    }

    // Supprimer un cours
    public void delete(Long id) {
        coursRepository.deleteById(id);
    }
}
