package net.springboot.marketplacemed.dao.entities;

import jakarta.persistence.*;
import lombok.*;
import net.springboot.marketplacemed.command.UtilisateurCommand;
import net.springboot.marketplacemed.enums.Role;

import java.util.List;

@Entity
@AllArgsConstructor @NoArgsConstructor @Getter @Setter @Builder
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String password;
    private String phone;

    @Enumerated(EnumType.STRING)
    private Role role;

    // Relation OneToMany avec Produit
    @OneToMany(mappedBy = "utilisateur", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Produit> produits;


//    public static Utilisateur create(UtilisateurCommand utilisateurCommand) {
//        Utilisateur utilisateur = new Utilisateur();
//        utilisateur.role = utilisateurCommand.getRole();  // Lier le rôle de UtilisateurCommand à Utilisateur
//        utilisateur.email = utilisateurCommand.getEmail();
//        utilisateur.nom = utilisateurCommand.getNom();
//        utilisateur.password = utilisateurCommand.getPassword();
//        utilisateur.phone = utilisateurCommand.getPhone();
//        utilisateur.prenom = utilisateurCommand.getPrenom();
//        return utilisateur;
//    }
}
