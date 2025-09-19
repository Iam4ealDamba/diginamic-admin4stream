package fr.iamdamba.admin4stream.services;

import fr.iamdamba.admin4stream.models.NotificationModel;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class NotificationService {

    private final List<NotificationModel> notifications = new ArrayList<>();

    public List<NotificationModel> getRecentNotifications() {
        return notifications;
    }

    public NotificationModel addNotification(NotificationModel notification) {
        notification.setCreatedAt(LocalDateTime.now());
        notifications.add(notification);
        return notification;
    }
}
