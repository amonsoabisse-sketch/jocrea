/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jocrea.jocrea.controllers;

/**
 *
 * @author DELL
 */


import com.jocrea.jocrea.models.Client;
import com.jocrea.jocrea.models.SaisieCommande;
import com.jocrea.jocrea.repository.ClientRepository;
import com.jocrea.jocrea.repository.SaisieCommandeRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/saisie-commande")
public class SaisieCommandeController {

    @Autowired
    private SaisieCommandeRepository commandeRepo;

    @Autowired
    private ClientRepository clientRepo;

    @GetMapping("/new")
    public String showForm(Model model) {
        model.addAttribute("commande", new SaisieCommande());
        model.addAttribute("clients", clientRepo.findAll()); // liste des clients pour le dropdown
        model.addAttribute("commandes", commandeRepo.findAll()); // liste existante pour modification/suppression
        return "saisie-commande";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute SaisieCommande commande, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("clients", clientRepo.findAll());
            model.addAttribute("commandes", commandeRepo.findAll());
            return "saisie-commande";
        }
        commande.setMontant(commande.getQuantite() * commande.getPrixUnitaire());
        commandeRepo.save(commande);
        return "redirect:/saisie-commande/new?success";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        commandeRepo.deleteById(id);
        return "redirect:/saisie-commande/new";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, Model model) {
        SaisieCommande commande = commandeRepo.findById(id).orElseThrow(() -> new IllegalArgumentException("Commande invalide:" + id));
        model.addAttribute("commande", commande);
        model.addAttribute("clients", clientRepo.findAll());
        model.addAttribute("commandes", commandeRepo.findAll());
        return "saisie-commande";
    }
}
