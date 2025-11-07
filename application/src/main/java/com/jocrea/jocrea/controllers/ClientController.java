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
import com.jocrea.jocrea.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/clients")
public class ClientController {

    @Autowired
    private ClientRepository clientRepo;

    // 📄 Afficher la liste des clients
    @GetMapping
    public String listClients(Model model) {
        model.addAttribute("clients", clientRepo.findAll());
        model.addAttribute("client", new Client());
        return "clients";
    }

    // ➕ Ajouter un client
    @PostMapping("/save")
    public String saveClient(@ModelAttribute Client client) {
        clientRepo.save(client);
        return "redirect:/clients?success";
    }

    // ✏️ Modifier un client
    @GetMapping("/edit/{id}")
    public String editClient(@PathVariable Long id, Model model) {
        model.addAttribute("client", clientRepo.findById(id).orElse(null));
        model.addAttribute("clients", clientRepo.findAll());
        return "clients";
    }

    // ❌ Supprimer un client
    @GetMapping("/delete/{id}")
    public String deleteClient(@PathVariable Long id) {
        clientRepo.deleteById(id);
        return "redirect:/clients?deleted";
    }
}
