package com.Tasks.Repository;

import com.Tasks.Pojo.Task;

public interface TaskCRUD {
    public abstract  void putTask(Task task);
    public void deleteTask(String id);
    public abstract Task getTask(String id);
    public abstract void updateTask(String id, Task task);
}
