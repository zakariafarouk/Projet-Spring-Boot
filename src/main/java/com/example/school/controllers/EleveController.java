package com.example.school.controllers;

import com.example.school.entities.Eleve;
import com.example.school.entities.Filiere;
import com.example.school.services.EleveService;
import com.example.school.services.FiliereService;
import com.example.school.services.CoursService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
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

    @GetMapping
    public String list(Model model) {
        model.addAttribute("eleves", eleveService.findAll());
        return "eleves/list";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("eleve", new Eleve());
        model.addAttribute("filieres", filiereService.findAll());
        model.addAttribute("cours", coursService.findAll());
        return "eleves/form";
    }

    @PostMapping("/save")
public String save(@ModelAttribute("eleve") Eleve eleve, @RequestParam("filiereId") Long filiereId) {
    Filiere filiere = filiereService.findById(filiereId);
    eleve.setFiliere(filiere);

    eleveService.save(eleve);
    return "redirect:/eleves";
}


    @GetMapping("/details/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("eleve", eleveService.findById(id));
        return "eleves/details";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        eleveService.delete(id);
        return "redirect:/eleves";
    }
}
