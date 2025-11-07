/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jocrea.jocrea.controllers;

/**
 *
 * @author DELL
 */


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/entreprise")
    public String entreprise() {
        return "entreprise"; // renvoie vers le fichier entreprise.html
    }
    
    @GetMapping("/commandes")
    public String commandes() {
        return "commandes"; // renvoie vers le fichier entreprise.html
    }
    
    
    
    @GetMapping("/commandes_listes")
    public String commandes_listes() {
        return "commandes_listes"; // renvoie vers le fichier entreprise.html
    }
    
    
    
    
}
