/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jocrea.jocrea.repository;

/**
 *
 * @author DELL
 */



import com.jocrea.jocrea.models.Visite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface VisiteRepository extends JpaRepository<Visite, Long> {

    @Query("SELECT v FROM Visite v WHERE v.dateVisite BETWEEN :start AND :end")
    List<Visite> findByPeriode(LocalDateTime start, LocalDateTime end);

    @Query("SELECT DISTINCT v.username FROM Visite v WHERE v.username IS NOT NULL")
    List<String> findUtilisateursDistincts();

    @Query("SELECT COUNT(DISTINCT v.ip) FROM Visite v WHERE v.dateVisite BETWEEN :start AND :end")
    Long countVisiteursUniques(LocalDateTime start, LocalDateTime end);

    @Query("SELECT v.page, COUNT(v) FROM Visite v WHERE v.dateVisite BETWEEN :start AND :end GROUP BY v.page ORDER BY COUNT(v) DESC")
    List<Object[]> countVisitesParPage(LocalDateTime start, LocalDateTime end);

    @Query("SELECT v FROM Visite v WHERE v.username = :username AND v.dateVisite BETWEEN :start AND :end")
    List<Visite> findByUtilisateurEtPeriode(String username, LocalDateTime start, LocalDateTime end);
}
