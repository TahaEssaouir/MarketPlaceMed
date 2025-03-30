package net.springboot.marketplacemed.dao.repository;

import net.springboot.marketplacemed.dao.entities.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduitRepository extends JpaRepository<Produit, Long> {
}
