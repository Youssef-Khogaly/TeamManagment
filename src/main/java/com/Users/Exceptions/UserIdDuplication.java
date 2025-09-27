package com.Users.Exceptions;

public class UserIdDuplication extends RuntimeException {
    public UserIdDuplication() {
        super("User Id exist before");
    }
}
