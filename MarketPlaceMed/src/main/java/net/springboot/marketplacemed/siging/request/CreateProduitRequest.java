package net.springboot.marketplacemed.siging.request;

import lombok.Getter;
import lombok.Setter;

@Setter @Getter
public class CreateProduitRequest {

    private String titre;
    private String description;
    private float prix;
    private String quantite;
    private String image;
    private Long utilisateur;
}
