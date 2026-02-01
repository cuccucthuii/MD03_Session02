package com.example.session02.repository;

import com.example.session02.model.entity.Task;

import java.util.ArrayList;
import java.util.List;

public class TaskRepository {
    List<Task> tasks = new ArrayList<>();

    public TaskRepository() {
        tasks.add(new Task(1,"Task A","Task Java",1,1));
        tasks.add(new Task(2,"Task B","Task Python",2,2));
        tasks.add(new Task(3,"Task C","Task C#",1,3));
    }

    public List<Task> findAll(){
        return tasks;
    }

    public Task save(Task task){
        tasks.add(task);
        return task;
    }

    public Task save(Task task, int id){
        Task exitingTask = tasks.stream()
                .filter(t -> t.getId() == id)
                .findFirst().orElse(null);
        if(exitingTask == null){
            return null;
        }
        exitingTask.setTitle(task.getTitle());
        exitingTask.setDescription(task.getDescription());
        exitingTask.setPriority(task.getPriority());
        exitingTask.setAssignedTo(task.getAssignedTo());
        return exitingTask;
    }

    public Task findById(int id){
        return tasks.stream()
                .filter(task -> task.getId() == id)
                .findFirst().orElse(null);
    }

    public Task deleteById(int id){
        Task exitingTask = tasks.stream()
                .filter(task -> task.getId() == id)
                .findFirst().orElse(null);
        if (exitingTask == null) return null;
        tasks.remove(exitingTask);
        return exitingTask;
    }
}
