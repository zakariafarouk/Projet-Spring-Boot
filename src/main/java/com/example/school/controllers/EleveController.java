package com.example.school.controllers;

import com.example.school.entities.Eleve;
import com.example.school.services.EleveService;
import com.example.school.services.FiliereService;
import com.example.school.services.CoursService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequestMapping("/eleves")
public class EleveController {

    @Autowired
    private EleveService eleveService;

    @Autowired
    private FiliereService filiereService;

    @Autowired
    private CoursService coursService;

    // Liste des élèves
    @GetMapping
    public String list(Model model) {
        model.addAttribute("eleves", eleveService.findAll());
        return "eleves/list";
    }

    // Formulaire ajout
    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("eleve", new Eleve());
        model.addAttribute("filieres", filiereService.findAll());
        model.addAttribute("cours", coursService.findAll());
        return "eleves/form";
    }

    // Sauvegarde
    @PostMapping("/save")
    public String save(Eleve eleve, @RequestParam Long filiereId) {
        eleveService.save(eleve, filiereId);
        return "redirect:/eleves";
    }

    // Détails élève
    @GetMapping("/details/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("eleve", eleveService.findById(id));
        return "eleves/details";
    }

    // Suppression
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        eleveService.delete(id);
        return "redirect:/eleves";
    }
}
