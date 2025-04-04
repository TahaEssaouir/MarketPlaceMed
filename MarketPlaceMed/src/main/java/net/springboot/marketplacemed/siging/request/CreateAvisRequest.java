package net.springboot.marketplacemed.siging.request;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter @Setter
public class CreateAvisRequest {

    private String note;
    private String commantaire;
    private Date dateAvis;

}
