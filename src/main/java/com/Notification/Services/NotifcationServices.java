package com.Notification.Services;

import com.Notification.Notification;
import com.Notification.Repo.NotificationRepo;
import com.Users.Exceptions.UserNotExist;
import com.Users.Pojo.User;
import com.Users.Services.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

@Service
public class NotifcationServices {

    private  List<Channel> channels;
    private final UserServices userServices;

    private final NotificationRepo notificationRepo;


    @Autowired
    public NotifcationServices(UserServices userServices, NotificationRepo notificationRepo, List<Channel> channels) {
        this.userServices = userServices;
        this.notificationRepo = notificationRepo;
        this.channels = channels;
    }
    public void addChannel(Channel channel){
        channels.add(channel);
    }
    public void notifiy(Notification notification) throws UserNotExist {
        List<User>users = new LinkedList<>();
        Arrays.stream(notification.getRecipientIDs()).forEach(id -> users.add(userServices.getUserById(id)));
        channels.forEach(channel -> {
            for(User user : users) {
                channel.sendNotification(user, notification.getMessage());
            }

        });
        notificationRepo.addNotification(notification);
    }
    public List<Notification> getNotificationsForUser(String id) throws UserNotExist {
        // you need to validate that user exist
        return notificationRepo.getNotificationForUser(id);
    }
}
