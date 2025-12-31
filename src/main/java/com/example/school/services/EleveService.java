package com.example.school.services;

import com.example.school.entities.Cours;
import com.example.school.entities.DossierAdministratif;
import com.example.school.entities.Eleve;
import com.example.school.entities.Filiere;
import com.example.school.repositories.CoursRepository;
import com.example.school.repositories.DossierAdministratifRepository;
import com.example.school.repositories.EleveRepository;
import com.example.school.repositories.FiliereRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class EleveService {

    @Autowired
    private EleveRepository eleveRepository;

    @Autowired
    private FiliereRepository filiereRepository;

    @Autowired
    private CoursRepository coursRepository;

    @Autowired
    private DossierAdministratifRepository dossierRepository;

    // ➕ Ajouter un élève + créer automatiquement son dossier administratif
    @Transactional
    public Eleve save(Eleve eleve, Long filiereId) {
        Filiere filiere = filiereRepository.findById(filiereId)
                .orElseThrow(() -> new RuntimeException("Filière introuvable"));

        eleve.setFiliere(filiere);

        // Sauvegarde de l'élève
        Eleve saved = eleveRepository.save(eleve);

        // Création du dossier administratif
        DossierAdministratif dossier = new DossierAdministratif();
        dossier.setEleve(saved);
        dossier.setDateCreation(LocalDate.now());

        String numero = filiere.getCode() + "-" + LocalDate.now().getYear() + "-" + saved.getId();
        dossier.setNumeroInscription(numero);
        dossierRepository.save(dossier);

        saved.setDossierAdministratif(dossier);
        return saved;
    }

    // 📋 Lister tous les élèves
    public List<Eleve> findAll() {
        return eleveRepository.findAll();
    }

    // 🔍 Trouver un élève par ID
    public Eleve findById(Long id) {
        return eleveRepository.findById(id).orElse(null);
    }

    // ❌ Supprimer un élève
    public void delete(Long id) {
        eleveRepository.deleteById(id);
    }

    // 📚 Inscrire un élève à plusieurs cours
    @Transactional
    public void inscrireAuxCours(Long eleveId, List<Long> coursIds) {
        Eleve eleve = eleveRepository.findById(eleveId)
                .orElseThrow(() -> new RuntimeException("Élève introuvable"));

        List<Cours> cours = coursRepository.findAllById(coursIds);
        eleve.setCours(cours);
    }
}
