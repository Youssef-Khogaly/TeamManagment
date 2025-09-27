package com.Application;

import com.Tasks.Service.TaskService;
import com.Users.Exceptions.UserNotExist;
import com.Users.Exceptions.UserPermissionDeniedException;
import com.Users.Pojo.User;
import com.Users.Pojo.UserRole;
import com.Users.Services.UserServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Scanner;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Supplier;

@Component
public class ConsolApp {
    private final TaskService taskService;
    private final UserServices userServices;
    private final Scanner sc;
    private final Map<UserRole, Supplier<User>> roleUserSupplierMap ;
    @Autowired
    public ConsolApp(TaskService taskService, UserServices userServices, Scanner sc, Map<UserRole, Supplier<User>> roleUserSupplierMap) {
        this.taskService = taskService;
        this.userServices = userServices;
        this.sc = sc;
        this.roleUserSupplierMap = roleUserSupplierMap;
    }



    public void run()
    {

    }
    boolean login() throws UserNotExist
    {
        System.out.println("Email:");
        String email = sc.nextLine();
        System.out.println("Password:");
        String password = sc.nextLine();
        return userServices.getUserByEmail(email).getPassword().equals(password);
    }
    boolean signup() throws UserNotExist {
        User usr;
        StringBuilder str = new StringBuilder(32);

        // --- 1. Select Role ---
        while (true) {
            System.out.println("Role " + UserRole.ENGINEER.toString().toLowerCase()
                    + " or " + UserRole.TEAMLEADER.toString().toLowerCase() + ":");

            String role = sc.nextLine().toLowerCase();
            try {
                usr = roleUserSupplierMap.get(UserRole.valueOf(role.toUpperCase())).get();
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid role, try again.");
            }
        }

        System.out.println("Username:");
        String username = sc.nextLine();
        usr.setName(username);

        System.out.println("Password:");
        String password = sc.nextLine();
        usr.setPassword(password);

        System.out.println("Email:");
        String email = sc.nextLine();
        usr.setEmail(email);

        usr.setId(UUID.randomUUID().toString());

        try {
            userServices.addUser(usr);
            System.out.println("User registered successfully with ID: " + usr.getId());
            return true;
        } catch (Exception ex) {
            System.out.println("Signup failed: " + ex.getMessage());
            return false;
        }
    }
}


