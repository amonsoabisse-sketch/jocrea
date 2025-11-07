/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jocrea.jocrea.models;

/**
 *
 * @author H
 */


import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Livraison {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Commande commande;

    @ManyToOne
    private Membre livreur;

    private String statut;
    private LocalDateTime dateLivraison = LocalDateTime.now();

    // Constructeurs
    public Livraison() {}

    public Livraison(Commande commande, Membre livreur, String statut) {
        this.commande = commande;
        this.livreur = livreur;
        this.statut = statut;
        this.dateLivraison = LocalDateTime.now();
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Commande getCommande() {
        return commande;
    }

    public void setCommande(Commande commande) {
        this.commande = commande;
    }

    public Membre getLivreur() {
        return livreur;
    }

    public void setLivreur(Membre livreur) {
        this.livreur = livreur;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public LocalDateTime getDateLivraison() {
        return dateLivraison;
    }

    public void setDateLivraison(LocalDateTime dateLivraison) {
        this.dateLivraison = dateLivraison;
    }
}
