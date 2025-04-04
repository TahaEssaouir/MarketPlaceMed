package net.springboot.marketplacemed.dao.repository;

import net.springboot.marketplacemed.dao.entities.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

}
