/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jocrea.jocrea.service;

/**
 *
 * @author H
 */


import com.jocrea.jocrea.models.Commande;
import com.jocrea.jocrea.repository.CommandeRepository;
import org.springframework.stereotype.Service;

@Service
public class CommandeService {

    private final CommandeRepository commandeRepository;

    public CommandeService(CommandeRepository commandeRepository) {
        this.commandeRepository = commandeRepository;
    }

    public Commande enregistrerCommande(Commande commande) {
        commande.setStatut("En attente");
        return commandeRepository.save(commande);
    }
}

