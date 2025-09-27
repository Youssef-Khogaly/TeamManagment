package com.Tasks.Service;

import Comments.Comment;
import com.Tasks.Exceptions.TaskAlreadyExsist;
import com.Tasks.Exceptions.TaskNotExsist;
import com.Tasks.Pojo.Task;
import com.Tasks.Pojo.TaskPriority;
import com.Tasks.Pojo.TaskStatus;
import com.Tasks.Repository.TaskRepo;
import com.Users.Exceptions.UserPermissionDeniedException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepo taskRepo;

    @Autowired
    public TaskService(TaskRepo taskRepo) {
        this.taskRepo = taskRepo;
    }
    public List<Task> getTasksAssignedTo(String userId ){
        return taskRepo.findByAssignee(userId);
    }
    public List<Task> getTasksByAssignee(String AssigneeID){
        return taskRepo.findByAssignee(AssigneeID);
    }
    public Task getTaskById(String id) throws TaskNotExsist  , UserPermissionDeniedException {
        Task task = taskRepo.getTask(id);
        if(task == null){
            throw new TaskNotExsist("Task with id " + id + " does not exist");
        }

        return task;
    }
    public void AddTask(Task task) throws TaskAlreadyExsist, UserPermissionDeniedException {
        taskRepo.putTask(task);
    }
    public void removeTask(String id) throws TaskNotExsist, UserPermissionDeniedException {
        taskRepo.deleteTask(id);
    }
    public void updateTaskTitle(String id, String title) throws TaskNotExsist, UserPermissionDeniedException {
        Task task = taskRepo.getTask(id);
        task.setTitle(title);
        taskRepo.updateTask(id,task);
    }
    public void updateTaskDescription(String id, String description) throws TaskNotExsist, UserPermissionDeniedException {
        Task task = taskRepo.getTask(id);
        task.setDescription(description);
        taskRepo.updateTask(id,task);
    }
    public void updateTaskPriority(String id, TaskPriority priority) throws TaskNotExsist, UserPermissionDeniedException {
        Task task = taskRepo.getTask(id);
        task.setPriority(priority);
        taskRepo.updateTask(id,task);
    }
    public void updateTaskStatus(String id, TaskStatus status) throws TaskNotExsist, UserPermissionDeniedException {
        Task task = taskRepo.getTask(id);
        task.setStatus(status);
        taskRepo.updateTask(id,task);
    }
    public void updateTaskStartDate(String id, LocalDate startDate) throws TaskNotExsist, UserPermissionDeniedException {
        Task task = taskRepo.getTask(id);
        task.setStartDate(startDate);
        taskRepo.updateTask(id,task);
    }
    public void updateTaskEndDate(String id, LocalDate endDate) throws TaskNotExsist, UserPermissionDeniedException {
        Task task = taskRepo.getTask(id);
        task.setStartDate(endDate);
        taskRepo.updateTask(id,task);
    }
    public void updateTaskAssignee(String taskid, String newAssigneeID) throws TaskNotExsist, UserPermissionDeniedException {
        Task task = taskRepo.getTask(taskid);
        // get user by id from user service
        // set task  assignee
        taskRepo.updateTask(taskid,task);
    }
    public void updateTaskAssigner(String taskid, String newAssignerID) throws TaskNotExsist, UserPermissionDeniedException {
        Task task = taskRepo.getTask(taskid);
        // get user by id from user service
        // set task  assigneer
        taskRepo.updateTask(taskid,task);
    }
    public void addCommentToTask(String id, Comment comment) throws TaskNotExsist, UserPermissionDeniedException {
        Task task = taskRepo.getTask(id);
        List<Comment> comments = task.getComments();
        comments.add(comment);
        taskRepo.updateTask(id,task);
    }
}
