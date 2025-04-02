package net.springboot.marketplacemed.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter @Getter
public class CategorieDTO {

    private Long id;
    private String nom;
    private List<Long> produitsIds;
}
