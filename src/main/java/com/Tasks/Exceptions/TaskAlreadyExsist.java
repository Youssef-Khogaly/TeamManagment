package com.Tasks.Exceptions;

public class TaskAlreadyExsist extends RuntimeException {
    public TaskAlreadyExsist(String TaskID) {
        super("Task " + TaskID + " already exists");
    }
}
