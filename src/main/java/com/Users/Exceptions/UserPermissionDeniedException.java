package com.Users.Exceptions;

public class UserPermissionDeniedException extends RuntimeException {
    public UserPermissionDeniedException(String message) {
        super(message);
    }
}
