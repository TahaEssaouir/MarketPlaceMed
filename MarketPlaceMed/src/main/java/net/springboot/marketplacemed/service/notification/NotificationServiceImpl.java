package net.springboot.marketplacemed.service.notification;

import lombok.AllArgsConstructor;
import net.springboot.marketplacemed.constants.NotificationException;
import net.springboot.marketplacemed.dao.entities.Notification;
import net.springboot.marketplacemed.dao.repository.NotificationRepository;
import net.springboot.marketplacemed.siging.request.CreateNotificationRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private  NotificationRepository notificationRepository;

    @Override
    public Notification createNotification(CreateNotificationRequest req) {
        Notification notification = Notification.builder()
                .message(req.getMessage())
                .dateNotification(req.getDateNotification())
                .build();
        return notificationRepository.save(notification);
    }

    @Override
    public String deleteNotification(Long id)throws NotificationException {
        if(!notificationRepository.existsById(id)){
            throw new NotificationException("Notification avec ID" + id + " n'existe pas");
        }
        notificationRepository.deleteById(id);
        return "Notification supprimée avec succès";
    }

    @Override
    public Notification updateNotification(Long id, Notification notification) throws NotificationException {
        Optional<Notification> existingNotification = notificationRepository.findById(id);
        if (existingNotification.isEmpty()) {
            throw new NotificationException("Notification avec ID " + id + " n'existe pas.");
        }
        notification.setId(id);
        return notificationRepository.save(notification);
    }

    @Override
    public Notification findNotificationById(Long id) throws NotificationException {
        return notificationRepository.findById(id)
                .orElseThrow(() -> new NotificationException("Notification avec ID " + id + " n'existe pas."));
    }

    @Override
    public List<Notification> getAllNotification() {
        return notificationRepository.findAll();
    }

}
