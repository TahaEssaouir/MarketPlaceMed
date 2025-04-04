package net.springboot.marketplacemed.siging.request;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter @Setter
public class CreateNotificationRequest {

    private String message;
    private Date dateNotification;
}
