/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jocrea.jocrea.controllers;

/**
 *
 * @author H
 */


import com.jocrea.jocrea.models.Commande;
import com.jocrea.jocrea.models.Livraison;
import com.jocrea.jocrea.models.Membre;
import com.jocrea.jocrea.repository.CommandeRepository;
import com.jocrea.jocrea.repository.LivraisonRepository;
import com.jocrea.jocrea.repository.MembreRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/livraisons")
public class LivraisonController {

    private final LivraisonRepository livraisonRepo;
    private final CommandeRepository commandeRepo;
    private final MembreRepository membreRepo;

    public LivraisonController(LivraisonRepository livraisonRepo, CommandeRepository commandeRepo, MembreRepository membreRepo) {
        this.livraisonRepo = livraisonRepo;
        this.commandeRepo = commandeRepo;
        this.membreRepo = membreRepo;
    }

    @GetMapping
    public String listLivraisons(Model model) {
        model.addAttribute("livraisons", livraisonRepo.findAll());
        model.addAttribute("livraison", new Livraison());
        model.addAttribute("commandes", commandeRepo.findAll());
        model.addAttribute("membres", membreRepo.findAll());
        return "livraisons";
    }

    @PostMapping("/save")
    public String saveLivraison(@ModelAttribute Livraison livraison, @RequestParam(required = false) Long commandeId, @RequestParam(required = false) Long livreurId) {
        if (commandeId != null) {
            Commande c = commandeRepo.findById(commandeId).orElse(null);
            livraison.setCommande(c);
        }
        if (livreurId != null) {
            Membre l = membreRepo.findById(livreurId).orElse(null);
            livraison.setLivreur(l);
        }
        livraisonRepo.save(livraison);
        return "redirect:/livraisons";
    }
}
