package com.example.session02.service;

import com.example.session02.model.entity.Task;

import java.util.List;

public interface ITaskService {
    List<Task> findAll();
    Task addTask(Task request);
    Task updateTask(int id,Task request);
    Task deleteTask(int id);
}
