package net.springboot.marketplacemed.web;


import lombok.AllArgsConstructor;
import net.springboot.marketplacemed.constants.NotificationException;
import net.springboot.marketplacemed.dao.entities.Notification;
import net.springboot.marketplacemed.service.notification.NotificationService;
import net.springboot.marketplacemed.siging.request.CreateNotificationRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Notification")
@AllArgsConstructor
public class NotificationContorller {

    private NotificationService notificationService;

    @PostMapping
    public ResponseEntity<Notification> createNotification(@RequestBody CreateNotificationRequest request) {
        return ResponseEntity.ok(notificationService.createNotification(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteNotification(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(notificationService.deleteNotification(id));
        } catch (NotificationException e)  {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateNotification(@PathVariable Long id, @RequestBody Notification notification) {
        try {
            return ResponseEntity.ok(notificationService.updateNotification(id, notification));
        } catch (NotificationException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findNotificationById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(notificationService.findNotificationById(id));
        } catch (NotificationException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<Notification>> getAllNotification() {
        return ResponseEntity.ok(notificationService.getAllNotification());
    }

}
