/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jocrea.jocrea.controllers;

/**
 *
 * @author DELL
 */



import com.jocrea.jocrea.models.Commande;
import com.jocrea.jocrea.repository.CommandeRepository;
import com.jocrea.jocrea.repository.MembreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/commandes-form")
public class CommandeFormController {

    @Autowired
    private CommandeRepository commandeRepository;

    @Autowired
    private MembreRepository membreRepository;

    /**
     * 🔹 Affiche la page du formulaire de commande (page indépendante)
     */
    @GetMapping
    public String afficherFormulaire(Model model) {
        model.addAttribute("commande", new Commande());
        model.addAttribute("membres", membreRepository.findAll());
        return "commandes-form"; // Fichier : templates/commandes-form.html
    }

    /**
     * 🔹 Enregistre la commande saisie
     */
    @PostMapping("/save")
    public String enregistrerCommande(@ModelAttribute Commande commande) {
        commandeRepository.save(commande);
        // Comme tu veux que la page soit indépendante :
        // on reste sur la même page après enregistrement
        return "commandes-form"; 
    }
}
