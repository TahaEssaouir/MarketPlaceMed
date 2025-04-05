package net.springboot.marketplacemed.dao.repository;

import net.springboot.marketplacemed.dao.entities.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProduitRepository extends JpaRepository<Produit, Long> {
    Optional<Produit> findProduitByTitre(String titre);
}
