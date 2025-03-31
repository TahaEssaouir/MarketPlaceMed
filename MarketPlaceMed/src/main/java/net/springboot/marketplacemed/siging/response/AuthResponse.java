package net.springboot.marketplacemed.siging.response;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AuthResponse {

    private String jwt;
    private String message;

}
