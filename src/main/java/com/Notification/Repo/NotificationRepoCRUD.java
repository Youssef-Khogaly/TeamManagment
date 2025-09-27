package com.Notification.Repo;

import com.Notification.Notification;

import java.util.List;

public interface NotificationRepoCRUD {


    public void addNotification(Notification notification);

    public void removeNotification(Notification notification);
    public void removeNotification(String notificationID);
    public void updateNotification(Notification notification);
    public void updateNotification(String notificationID , Notification notification);
}
