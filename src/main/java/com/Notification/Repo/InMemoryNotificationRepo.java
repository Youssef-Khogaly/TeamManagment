package com.Notification.Repo;

import com.Notification.Notification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;
import java.util.stream.Collectors;

@Repository
public class InMemoryNotificationRepo extends NotificationRepo {
    private final NavigableSet<Notification> notifications;

    @Autowired
    public InMemoryNotificationRepo(NavigableSet<Notification> notifications) {
        this.notifications = notifications;
    }


    @Override
    public void addNotification(Notification notification) {
        notifications.add(notification);
    }

    @Override
    public List<Notification> getNotificationForUser(String usrID) {
        return notifications.stream().filter(n -> n.getId().equals(usrID)).collect(Collectors.toList());
    }

    @Override
    public void removeNotification(Notification notification) {
        notifications.removeIf(n -> n.getId().equals(notification.getId()));
    }

    @Override
    public void removeNotification(String notificationID) {
        notifications.removeIf(n -> n.getId().equals(notificationID));
    }

    @Override
    public void updateNotification(Notification notification) {
        updateNotification(notification.getId(),notification);
    }

    @Override
    public void updateNotification(String notificationID, Notification notification) {
        Notification n = new Notification();
        n.setId(notificationID);
        Notification toUpdate = notifications.floor(n);
        if(toUpdate != null && toUpdate.getId().equals(notificationID)){
            toUpdate = notification;
        }
    }
}
