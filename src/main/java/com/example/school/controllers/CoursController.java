package com.example.school.controllers;

import com.example.school.entities.Cours;
import com.example.school.services.CoursService;
import com.example.school.services.FiliereService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequestMapping("/cours")
public class CoursController {

    @Autowired
    private CoursService coursService;

    @Autowired
    private FiliereService filiereService;

    // Liste des cours
    @GetMapping
    public String list(Model model) {
        model.addAttribute("cours", coursService.findAll());
        return "cours/list";
    }

    // Formulaire ajout
    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("cours", new Cours());
        model.addAttribute("filieres", filiereService.findAll());
        return "cours/form";
    }

    // Sauvegarde
    @PostMapping("/save")
    public String save(Cours cours, @RequestParam Long filiereId) {
        coursService.save(cours, filiereId);
        return "redirect:/cours";
    }

    // Suppression
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        coursService.delete(id);
        return "redirect:/cours";
    }
}
