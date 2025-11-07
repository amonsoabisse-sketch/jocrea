/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jocrea.jocrea.controllers;

/**
 *
 * @author H
 */



import com.jocrea.jocrea.models.Membre;
import com.jocrea.jocrea.repository.MembreRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/membres")
public class MembreController {

    private final MembreRepository membreRepo;

    public MembreController(MembreRepository membreRepo) {
        this.membreRepo = membreRepo;
    }

    @GetMapping
    public String listMembres(Model model) {
        model.addAttribute("membres", membreRepo.findAll());
        model.addAttribute("membre", new Membre());
        return "membres";
    }

    @PostMapping("/save")
    public String saveMembre(@ModelAttribute Membre membre) {
        membreRepo.save(membre);
        return "redirect:/membres";
    }
}
