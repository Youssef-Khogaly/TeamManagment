package com.Tasks.Repository;

import com.Tasks.Exceptions.TaskAlreadyExsist;
import com.Tasks.Exceptions.TaskNotExsist;
import com.Tasks.Pojo.Task;
import com.Tasks.Pojo.TaskPriority;
import com.Tasks.Pojo.TaskStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@Repository
public class InMemoryTaskRepo extends TaskRepo implements TaskQuery{
    private final Map<String, Task> idTaskMap ;

    @Autowired
    public InMemoryTaskRepo(Map<String, Task> idTaskMap) {
        this.idTaskMap = idTaskMap;
    }



    @Override
    public boolean isExists(String taskId) {
        return idTaskMap.containsKey(taskId);
    }

    @Override
    public List<Task> findByAssignee(String empID) {

        Predicate<Map.Entry<String,Task>> filterByID = (entry) -> {
            return entry.getValue().getAssignee().getId().equals(empID);
        };

        return idTaskMap.entrySet().stream().filter(filterByID).map(Map.Entry::getValue).collect(Collectors.toCollection(ArrayList::new));
    }

    @Override
    public List<Task> findByAssigner(String AssignerID)  {

        Predicate<Map.Entry<String,Task>> filterByID = entry -> {
            return entry.getValue().getAssigner().getId().equals(AssignerID);
        };

        return idTaskMap.entrySet().stream().filter(filterByID).map(Map.Entry::getValue).collect(Collectors.toList());
    }

    @Override
    public List<Task> getAllTasks() {
        return new ArrayList<>(idTaskMap.values());
    }

    @Override
    public List<Task> findByPriorityForAssigner(String ID, TaskPriority ... priority) {
        return findByAssigner(ID).stream().filter(task -> Arrays.stream(priority).anyMatch( v -> v.equals(task.getPriority()))).collect(Collectors.toCollection(ArrayList::new));
    }

    @Override
    public List<Task> findByPriorityForAssignee(String AssigneeID , TaskPriority ... priority) {
        return findByAssigner(AssigneeID).stream().filter(task -> Arrays.stream(priority).anyMatch( v -> v.equals(task.getPriority()))).collect(Collectors.toCollection(ArrayList::new));
    }

    @Override
    public List<Task> findTasksByMultipleStatuses(TaskStatus... statuses) {
        return idTaskMap.values().stream().filter(task -> Arrays.stream(statuses).anyMatch( v -> v.equals(task.getStatus()))).collect(Collectors.toList());
    }

    @Override
    public void putTask(Task task) throws TaskAlreadyExsist {
        boolean existBefore = null !=  idTaskMap.putIfAbsent(task.getId(), task);

        if(existBefore)
            throw new TaskAlreadyExsist(task.getId());
    }

    @Override
    public void deleteTask(String id) {
        if(isExists(id)){
            idTaskMap.remove(id);
        }else {
            throw new TaskNotExsist("task with id " + id +  " is not exists");
        }
    }

    @Override
    public Task getTask(String id) {

        Task task = idTaskMap.get(id);
        if(task == null){ throw new TaskNotExsist("task with id " + id + " is not exists"); }

        return task;
    }

    @Override
    public void updateTask(String id, Task updatedtask) {
        if(isExists(id)){
            throw  new TaskNotExsist("task with id " + id + " is not exists");
        }
        idTaskMap.put(id, updatedtask);
    }

    @Override
    public List<Task> dueDatePassedTasksForAssignee(String assigneeID) {
        Predicate<Map.Entry<String,Task>> filterTasks = entry -> {
            return  entry.getValue().getAssignee().getId().equals(assigneeID);
        };
        return idTaskMap.entrySet().stream().filter(filterTasks).map(Map.Entry::getValue).collect(Collectors.toList());
    }

    @Override
    public List<Task> dueDatePassedTasksForAssigner(String assignerID) {
        Predicate<Map.Entry<String,Task>> filterTasks = entry -> {
            return  entry.getValue().getAssigner().getId().equals(assignerID);
        };

        return idTaskMap.entrySet().stream().filter(filterTasks).map(Map.Entry::getValue).collect(Collectors.toList());
    }

    @Override
    public List<Task> getTasksByStatusForAssignee(String assigneeID, TaskStatus status) {
        Predicate<Map.Entry<String,Task>> filterTasks = entry -> {
            return  entry.getValue().getAssignee().getId().equals(assigneeID);
        };
        Predicate<Task> filterStatus = (task) -> {
            return task.getStatus().equals(status);
        };

        return idTaskMap.entrySet().stream().filter(filterTasks).map(Map.Entry::getValue).filter(filterStatus).collect(Collectors.toList());
    }

    @Override
    public List<Task> getTasksByStatusForAssigner(String assignerID, TaskStatus status) {
        Predicate<Map.Entry<String,Task>> filterTasks = entry -> {
            return  entry.getValue().getAssigner().getId().equals(assignerID);
        };
        Predicate<Task> filterStatus = (task) -> {
            return task.getStatus().equals(status);
        };

        return idTaskMap.entrySet().stream().filter(filterTasks).map(Map.Entry::getValue).filter(filterStatus).collect(Collectors.toList());
    }
}
