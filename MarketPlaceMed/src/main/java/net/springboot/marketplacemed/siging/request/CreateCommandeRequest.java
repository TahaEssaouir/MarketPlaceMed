package net.springboot.marketplacemed.siging.request;

import lombok.Getter;
import lombok.Setter;

import java.sql.Date;

@Setter @Getter
public class CreateCommandeRequest {

    private String nomCom;
    private Date dateCom;
    private String Statut;
}
