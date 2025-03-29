package net.springboot.marketplacemed.dao.entities;

import jakarta.persistence.*;
import lombok.*;
import net.springboot.marketplacemed.command.UtilisateurCommand;
import net.springboot.marketplacemed.enums.Role;

@Entity
@AllArgsConstructor @NoArgsConstructor @ToString @Getter  @Setter @Builder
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


    public static Utilisateur create(UtilisateurCommand utilisateurCommand) {
        Utilisateur utilisateur = new Utilisateur();
        utilisateur.role = utilisateurCommand.getRole();
        utilisateur.email = utilisateurCommand.getEmail();
        utilisateur.nom = utilisateurCommand.getNom();
        utilisateur.password = utilisateurCommand.getPassword();
        utilisateur.phone = utilisateur.getPhone();
        return utilisateur;
    }
}
