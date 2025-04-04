package net.springboot.marketplacemed.dao.repository;

import net.springboot.marketplacemed.dao.entities.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {

    Utilisateur findByEmail(String email);
    Utilisateur existsByPassword(String password);
}
