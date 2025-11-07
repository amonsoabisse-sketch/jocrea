/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jocrea.jocrea.controllers;

/**
 *
 * @author DELL
 */



import com.jocrea.jocrea.dto.CommandeClientDTO;
import com.jocrea.jocrea.models.Client;
import com.jocrea.jocrea.models.Commande;
import com.jocrea.jocrea.repository.ClientRepository;
import com.jocrea.jocrea.repository.CommandeRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/commandes")
public class CommandeController {

    @Autowired
    private ClientRepository clientRepo;

    @Autowired
    private CommandeRepository commandeRepo;

    @GetMapping("/new")
    public String showCommandeForm(Model model) {
        model.addAttribute("commandeClientDTO", new CommandeClientDTO());
        return "commande-client";
    }

    @PostMapping("/save")
    public String saveCommande(@Valid @ModelAttribute CommandeClientDTO dto, BindingResult result) {
        if (result.hasErrors()) {
            return "commande-client";
        }

        // Calculer le montant automatiquement
        dto.setMontant(dto.getQuantite() * dto.getPrixUnitaire());

        // Créer et sauvegarder le client
        Client client = new Client();
        client.setNom(dto.getNom());
        client.setPrenom(dto.getPrenom());
        client.setFonction(dto.getFonction());
        client.setLieuHabitation(dto.getLieuHabitation());
        Client savedClient = clientRepo.save(client);

        // Créer et sauvegarder la commande
        Commande commande = new Commande();
        commande.setProduit(dto.getProduit());
        commande.setQuantite(dto.getQuantite());
        commande.setMontant(dto.getMontant());
        commande.setDateCommande(dto.getDateCommande());
        commande.setClient(savedClient);
        commandeRepo.save(commande);

        return "redirect:/commandes/new?success";
    }
}
