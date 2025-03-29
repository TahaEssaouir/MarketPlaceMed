package net.springboot.marketplacemed.dto;

import lombok.Getter;
import lombok.Setter;
import net.springboot.marketplacemed.enums.Role;

@Setter @Getter
public class UtilisateurDTO {

    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private Role role;
}
