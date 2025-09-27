package com.Users.Services;

import com.Users.Exceptions.UserNotExist;
import com.Users.Exceptions.UserPermissionDeniedException;
import com.Users.Pojo.AbstractEmployee;
import com.Users.Pojo.User;
import com.Users.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServices {
    private final UserRepo userRepo;

    @Autowired
    public UserServices(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public User getUserById(String id) throws UserNotExist {
        return userRepo.getUserByID(id);
    }
    public List<AbstractEmployee> getUsersbyManager(String managerID) throws UserNotExist , UserPermissionDeniedException {
        return userRepo.getUsersByManager(managerID);
    }
    public User getUserByEmail(String email) throws UserNotExist {
        return userRepo.getUserByEmail(email);
    }
    public void addUser(User user){
        userRepo.addUser(user);
    }
}
