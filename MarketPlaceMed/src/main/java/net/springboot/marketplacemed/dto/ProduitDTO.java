package net.springboot.marketplacemed.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProduitDTO {

    private String titre;
    private String description;
    private float prix;
    private String quantite;
    private String image;
    private Long categorieId;
    private String categorieNom;
}
