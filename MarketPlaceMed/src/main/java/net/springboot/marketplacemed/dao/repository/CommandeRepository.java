package net.springboot.marketplacemed.dao.repository;

import net.springboot.marketplacemed.dao.entities.Commande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface CommandeRepository extends JpaRepository<Commande, Long> {
    @Query("SELECT c FROM Commande c WHERE c.nomCommande = :nomCommande")
    Optional<Commande> findCommandeByNom(@Param("nomCommande") String nomCommande);
}

