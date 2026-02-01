package com.example.session02.service.impl;

import com.example.session02.model.entity.Task;
import com.example.session02.model.entity.User;
import com.example.session02.repository.TaskRepository;
import com.example.session02.service.ITaskService;
import com.example.session02.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ITaskServiceImpl implements ITaskService {

    @Autowired
    private IUserService userService;

    private TaskRepository taskRepository;

    public ITaskServiceImpl() {
        taskRepository = new TaskRepository();
    }

    @Override
    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    @Override
    public Task addTask(Task request) {
        Task task = new Task();
        task.setId(request.getId());
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setPriority(request.getPriority());
        task.setAssignedTo(request.getAssignedTo());
        User user = userService.findById(request.getAssignedTo());
        if (user == null) {
            return null;
        }
        return taskRepository.save(task);
    }

    @Override
    public Task updateTask(int id, Task request) {
        Task t = taskRepository.findById(id);
        if (t == null) {
            return null;
        }
        t.setTitle(request.getTitle());
        t.setDescription(request.getDescription());
        t.setPriority(request.getPriority());
        t.setAssignedTo(request.getAssignedTo());
        User user = userService.findById(request.getAssignedTo());
        if (user == null) {
            return null;
        }
        return taskRepository.save(t, id);
    }

    @Override
    public Task deleteTask(int id) {
        return taskRepository.deleteById(id);
    }
}
