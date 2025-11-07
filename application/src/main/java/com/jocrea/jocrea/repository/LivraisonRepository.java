package com.jocrea.jocrea.repository;

import com.jocrea.jocrea.models.Livraison;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LivraisonRepository extends JpaRepository<Livraison, Long> {
    // Toutes les méthodes CRUD disponibles automatiquement
}
