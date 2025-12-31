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

    public Filiere save(Filiere filiere) {
        return filiereRepository.save(filiere);
    }

    public List<Filiere> findAll() {
        return filiereRepository.findAll();
    }

    public Filiere findById(Long id) {
        return filiereRepository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        filiereRepository.deleteById(id);
    }
}
