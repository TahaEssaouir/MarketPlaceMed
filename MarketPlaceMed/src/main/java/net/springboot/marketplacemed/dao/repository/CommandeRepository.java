package net.springboot.marketplacemed.dao.repository;

import net.springboot.marketplacemed.dao.entities.Commande;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommandeRepository extends JpaRepository<Commande, Long> {
}
