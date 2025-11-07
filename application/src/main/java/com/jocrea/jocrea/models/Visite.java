/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jocrea.jocrea.models;

/**
 *
 * @author DELL
 */



import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Visite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String page;
    private String username; // nom d'utilisateur connecté (ou "Visiteur")
    private String ip;       // pour identifier un visiteur unique non connecté
    private LocalDateTime dateVisite;

    // ✅ Constructeurs
    public Visite() {}

    public Visite(String page, String username, String ip, LocalDateTime dateVisite) {
        this.page = page;
        this.username = username;
        this.ip = ip;
        this.dateVisite = dateVisite;
    }

    // ✅ Getters & Setters
    public Long getId() { return id; }
    public String getPage() { return page; }
    public void setPage(String page) { this.page = page; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getIp() { return ip; }
    public void setIp(String ip) { this.ip = ip; }

    public LocalDateTime getDateVisite() { return dateVisite; }
    public void setDateVisite(LocalDateTime dateVisite) { this.dateVisite = dateVisite; }
}
