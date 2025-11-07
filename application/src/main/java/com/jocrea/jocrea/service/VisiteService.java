/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jocrea.jocrea.service;

/**
 *
 * @author DELL
 */




import com.jocrea.jocrea.models.Visite;
import com.jocrea.jocrea.repository.VisiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class VisiteService {

    @Autowired
    private VisiteRepository visiteRepository;

    public List<Visite> getVisitesParPeriode(LocalDateTime start, LocalDateTime end) {
        return visiteRepository.findByPeriode(start, end);
    }

    public List<Object[]> getPagesLesPlusVisitees(LocalDateTime start, LocalDateTime end) {
        return visiteRepository.countVisitesParPage(start, end);
    }

    public List<String> getUtilisateursDistincts() {
        return visiteRepository.findUtilisateursDistincts();
    }

    public Long getVisiteursUniques(LocalDateTime start, LocalDateTime end) {
        return visiteRepository.countVisiteursUniques(start, end);
    }

    public List<Visite> getVisitesParUtilisateur(String username, LocalDateTime start, LocalDateTime end) {
        return visiteRepository.findByUtilisateurEtPeriode(username, start, end);
    }

    /**
     * Enregistre une nouvelle visite dans la base.
     */
    public void enregistrerVisite(String ip, String page, String utilisateur) {
        Visite visite = new Visite();
        visite.setIp(ip);
        visite.setPage(page);
        visite.setUsername(utilisateur);
        visite.setDateVisite(LocalDateTime.now());
        visiteRepository.save(visite);
    }
}
