package com.Users.Exceptions;

public class UserEmailDuplication extends RuntimeException {
    public UserEmailDuplication() {
        super("User Email exist");
    }
}
