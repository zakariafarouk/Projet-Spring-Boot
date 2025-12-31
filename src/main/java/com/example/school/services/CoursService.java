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

    public Cours save(Cours cours, Long filiereId) {
        Filiere filiere = filiereRepository.findById(filiereId)
                .orElseThrow(() -> new RuntimeException("Filière introuvable"));

        cours.setFiliere(filiere);
        return coursRepository.save(cours);
    }

    public List<Cours> findAll() {
        return coursRepository.findAll();
    }

    public Cours findById(Long id) {
        return coursRepository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        coursRepository.deleteById(id);
    }
}
