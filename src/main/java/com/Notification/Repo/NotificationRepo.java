package com.Notification.Repo;

import com.Notification.Notification;

import java.util.List;

public abstract class NotificationRepo  implements NotificationRepoCRUD {
    public abstract  List<Notification> getNotificationForUser(String usrID);
}
