package com.Application.AppConfig;


import com.Notification.Notification;
import com.Tasks.Pojo.Task;
import com.Users.Pojo.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.util.*;
import java.util.function.Supplier;

@Configuration
@ComponentScan("com")
public class AppConfiguration {


    @Bean
    Map<String, Task> idTaskMap() {
        return new HashMap<String, Task>();
    }

    @Bean
     Map<String, User>emailUserMap() {
        return new HashMap<String,User>();
    }

    @Bean
    Map<String,User> idUserMap() {
        return new HashMap<String,User>();
    }

    @Bean
    NavigableSet<Notification> notifications() {
        return new TreeSet<Notification>();
    }

    @Bean
    Scanner sc() {
        return new Scanner(System.in);
    }

    @Bean
    Map<UserRole, Supplier<User>> bean() {
        Map<UserRole, Supplier<User>> map = new HashMap<>();
        map.put(UserRole.TEAMLEADER, TeamLeader::new);
        map.put(UserRole.ENGINEER, Engineer::new);
        return map;
    }
}
