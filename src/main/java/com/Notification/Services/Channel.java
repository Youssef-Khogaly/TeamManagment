package com.Notification.Services;

import com.Notification.Notification;
import com.Users.Pojo.User;

public interface Channel {

    void sendNotification(User usr , String message);
}
