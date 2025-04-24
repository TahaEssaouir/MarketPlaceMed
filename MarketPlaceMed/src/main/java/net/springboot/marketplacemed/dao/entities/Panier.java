package net.springboot.marketplacemed.dao.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;


@Entity
@AllArgsConstructor @NoArgsConstructor @Getter @Setter @ToString @Builder
public class Panier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "utilisateur_id")
    private Utilisateur utilisateur;

    private double total=0.0;  // Montant total du panier

    private LocalDateTime dateCreation;  // Date de création du panier

    private boolean actif;  // Si le panier est toujours actif (non commandé)

    }