package com.example.school.controllers;

import com.example.school.entities.Filiere;
import com.example.school.services.FiliereService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequestMapping("/filieres")
public class FiliereController {

    @Autowired
    private FiliereService filiereService;

    // Liste des filières
    @GetMapping
    public String list(Model model) {
        model.addAttribute("filieres", filiereService.findAll());
        return "filieres/list";
    }

    // Formulaire ajout
    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("filiere", new Filiere());
        return "filieres/form";
    }

    // Sauvegarde
    @PostMapping("/save")
    public String save(Filiere filiere) {
        filiereService.save(filiere);
        return "redirect:/filieres";
    }

    // Détails (élèves + cours)
    @GetMapping("/details/{id}")
    public String details(@PathVariable Long id, Model model) {
        Filiere filiere = filiereService.findById(id);
        model.addAttribute("filiere", filiere);
        model.addAttribute("eleves", filiere.getEleves());
        model.addAttribute("cours", filiere.getCours());
        return "filieres/details";
    }

    // Suppression
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        filiereService.delete(id);
        return "redirect:/filieres";
    }
}
