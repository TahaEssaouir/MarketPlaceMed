package net.springboot.marketplacemed.dao.repository;

import net.springboot.marketplacemed.dao.entities.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CategorieRepository extends JpaRepository<Categorie, Long> {
}
