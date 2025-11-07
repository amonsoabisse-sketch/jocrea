/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jocrea.jocrea.dto;

/**
 *
 * @author DELL
 */


import java.time.LocalDateTime;
import jakarta.validation.constraints.*;

public class CommandeClientDTO {

    // Infos Client
    @NotBlank(message = "Le nom est obligatoire")
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    private String prenom;

    private String fonction;
    private String lieuHabitation;

    // Infos Commande
    @NotBlank(message = "Le produit est obligatoire")
    private String produit;

    @Min(value = 1, message = "La quantité doit être au moins 1")
    private int quantite;

    @DecimalMin(value = "0.0", inclusive = false, message = "Le prix doit être supérieur à 0")
    private double prixUnitaire;

    private double montant;

    private LocalDateTime dateCommande = LocalDateTime.now();

    // Getters & Setters
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getFonction() { return fonction; }
    public void setFonction(String fonction) { this.fonction = fonction; }

    public String getLieuHabitation() { return lieuHabitation; }
    public void setLieuHabitation(String lieuHabitation) { this.lieuHabitation = lieuHabitation; }

    public String getProduit() { return produit; }
    public void setProduit(String produit) { this.produit = produit; }

    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }

    public double getPrixUnitaire() { return prixUnitaire; }
    public void setPrixUnitaire(double prixUnitaire) { this.prixUnitaire = prixUnitaire; }

    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }

    public LocalDateTime getDateCommande() { return dateCommande; }
    public void setDateCommande(LocalDateTime dateCommande) { this.dateCommande = dateCommande; }
}
