package net.springboot.marketplacemed.dao.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@AllArgsConstructor @NoArgsConstructor @ToString @Getter @Setter @Builder
public class Avis {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String note;
    private String commantaire;
    private Date dateAvis;

    @OneToOne
    @JoinColumn( name = "utilisateurID", nullable = false)
    private Utilisateur utilisateur;

}
