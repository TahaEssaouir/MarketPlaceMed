package net.springboot.marketplacemed.dao.repository;

import net.springboot.marketplacemed.dao.entities.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface CategorieRepository extends JpaRepository<Categorie, Long> {

    Optional<Categorie> getCategorieBynonCategorie(String nonCategorie);
    

    Optional<Categorie> findBynonCategorie(String nonCategorie);

    boolean existsBynonCategorie(String nonCategorie);

    void deleteBynonCategorie(String nonCategorie);
}
