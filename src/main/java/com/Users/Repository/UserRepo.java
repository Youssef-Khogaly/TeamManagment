package com.Users.Repository;

import com.Users.Pojo.AbstractEmployee;
import com.Users.Pojo.User;
import com.Users.Pojo.UserRole;

import java.util.List;

public abstract class UserRepo {

    public abstract User getUserByUsername(String username);
    public abstract User getUserByEmail(String email);
    public abstract User getUserByID(String ID);
    public abstract void addUser(User user);
    public abstract List<User> getAllUsers();
    public abstract List<User> getUsersByRole(UserRole ... role);
    public abstract List<AbstractEmployee> getUsersByManager(String usrID);
    // Update / delete
    public abstract void updateUser(User user);
    public abstract void deleteUserByID(String id);
    public abstract void deleteUserByEmail(String email);
}
