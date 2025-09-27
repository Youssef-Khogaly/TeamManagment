package com.Users.Exceptions;

public class UserNotExist extends RuntimeException {
    public UserNotExist(String NameOrEmailOrId) {
        super("User with" +NameOrEmailOrId+ " does not exist");
    }
}
