package net.springboot.marketplacemed.service.notification;

import net.springboot.marketplacemed.constants.NotificationException;
import net.springboot.marketplacemed.dao.entities.Notification;
import net.springboot.marketplacemed.siging.request.CreateNotificationRequest;

import java.util.List;

public interface NotificationService {

    public Notification createNotification(CreateNotificationRequest req);

    public String deleteNotification(Long id) throws NotificationException;

    public Notification updateNotification(Long id,Notification notification) throws NotificationException;

   public Notification findNotificationById(Long id) throws NotificationException;

   public List<Notification> getAllNotification();
}
