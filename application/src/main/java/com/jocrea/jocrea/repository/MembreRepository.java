/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jocrea.jocrea.repository;

/**
 *
 * @author H
 */



import com.jocrea.jocrea.models.Membre;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MembreRepository extends JpaRepository<Membre, Long> {

    Optional<Membre>  findByEmail(String email);
    // Tu peux ajouter des méthodes personnalisées si besoin plus tard
}
