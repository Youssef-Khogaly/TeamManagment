package com.Tasks.Repository;

import com.Tasks.Pojo.Task;
import com.Tasks.Pojo.TaskPriority;
import com.Tasks.Pojo.TaskStatus;

import java.util.List;

public interface TaskQuery {

    List<Task> dueDatePassedTasksForAssignee(String assigneeID);
    List<Task> dueDatePassedTasksForAssigner(String assignerID);
    List<Task> getTasksByStatusForAssignee(String assigneeID, TaskStatus status);
    List<Task> getTasksByStatusForAssigner(String assignerID, TaskStatus status);

    public abstract boolean isExists(String taskId);
    public abstract   List<Task> findByAssignee(String Employee);
    public abstract   List<Task> findByAssigner(String AssignerID);
    public abstract   List<Task>  getAllTasks();
    public abstract   List<Task>  findByPriorityForAssigner(String ID , TaskPriority... priority);
    public abstract   List<Task>  findByPriorityForAssignee(String AssigneeID, TaskPriority ... priority);
    public abstract  List<Task> findTasksByMultipleStatuses(TaskStatus... statuses);
}
