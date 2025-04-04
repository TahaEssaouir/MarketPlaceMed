package net.springboot.marketplacemed.siging.request;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter @Setter
public class CreateReclamationRequest {

    private String sujet;
    private String message;
    private Date dateReclamation;
    private String statutReclamation;
}
