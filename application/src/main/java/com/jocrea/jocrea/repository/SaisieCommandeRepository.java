/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jocrea.jocrea.repository;

/**
 *
 * @author DELL
 */


import com.jocrea.jocrea.models.SaisieCommande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SaisieCommandeRepository extends JpaRepository<SaisieCommande, Long> {
}
