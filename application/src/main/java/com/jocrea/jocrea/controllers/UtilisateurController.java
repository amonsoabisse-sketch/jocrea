/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jocrea.jocrea.controllers;

/**
 *
 * @author DELL
 */


import com.jocrea.jocrea.models.Utilisateur;
import com.jocrea.jocrea.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/utilisateurs")
public class UtilisateurController {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @GetMapping
    public String listeUtilisateurs(Model model) {
        model.addAttribute("utilisateurs", utilisateurRepository.findAll());
        model.addAttribute("utilisateur", new Utilisateur());
        return "utilisateurs";
    }

    @PostMapping("/save")
    public String enregistrerUtilisateur(@ModelAttribute Utilisateur utilisateur) {
        utilisateurRepository.save(utilisateur);
        return "redirect:/utilisateurs";
    }

    @GetMapping("/edit/{id}")
    public String modifierUtilisateur(@PathVariable Long id, Model model) {
        model.addAttribute("utilisateur", utilisateurRepository.findById(id).orElse(null));
        model.addAttribute("utilisateurs", utilisateurRepository.findAll());
        return "utilisateurs";
    }

    @GetMapping("/delete/{id}")
    public String supprimerUtilisateur(@PathVariable Long id) {
        utilisateurRepository.deleteById(id);
        return "redirect:/utilisateurs";
    }
    
    // Afficher le profil d'un utilisateur
@GetMapping("/{id}")
public String profilUtilisateur(@PathVariable Long id, Model model) {
    Utilisateur utilisateur = utilisateurRepository.findById(id).orElse(null);
    if (utilisateur == null) {
        return "redirect:/utilisateurs"; // si utilisateur introuvable, retour à la liste
    }
    model.addAttribute("utilisateur", utilisateur);
    return "utilisateur-profil";
}

    
    
}
