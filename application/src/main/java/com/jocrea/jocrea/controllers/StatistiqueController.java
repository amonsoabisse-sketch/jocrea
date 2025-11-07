/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jocrea.jocrea.controllers;

import com.jocrea.jocrea.repository.CommandeRepository;
import com.jocrea.jocrea.repository.LivraisonRepository;
import com.jocrea.jocrea.repository.MembreRepository;
import com.jocrea.jocrea.repository.UtilisateurRepository;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 *
 * @author DELL
 */
@Controller
@RequestMapping("/statistiques")
public class StatistiqueController {

    private final CommandeRepository commandeRepo;
    private final LivraisonRepository livraisonRepo;
    private final UtilisateurRepository utilisateurRepo;
    private final MembreRepository membreRepo;

    public StatistiqueController(CommandeRepository commandeRepo,
                                 LivraisonRepository livraisonRepo,
                                 UtilisateurRepository utilisateurRepo,
                                 MembreRepository membreRepo) {
        this.commandeRepo = commandeRepo;
        this.livraisonRepo = livraisonRepo;
        this.utilisateurRepo = utilisateurRepo;
        this.membreRepo = membreRepo;
    }

    @GetMapping
    public String statistiques(Model model) {
        model.addAttribute("totalCommandes", commandeRepo.count());
        model.addAttribute("totalLivraisons", livraisonRepo.count());
        model.addAttribute("totalUtilisateurs", utilisateurRepo.count());
        model.addAttribute("totalMembres", membreRepo.count());

        // Données pour graphiques (exemple simplifié)
        model.addAttribute("mois", List.of("Jan","Fév","Mar","Avr","Mai","Juin"));
        model.addAttribute("commandesParMois", List.of(10,20,15,30,25,40));

        return "statistiques";
    }
}
