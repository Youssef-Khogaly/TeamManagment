package com.Tasks.Exceptions;

public class TaskNotExsist extends RuntimeException {
    public TaskNotExsist(String message) {
        super(message);
    }
}
