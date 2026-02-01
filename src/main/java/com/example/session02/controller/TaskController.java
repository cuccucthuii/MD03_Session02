package com.example.session02.controller;

import com.example.session02.model.entity.Task;
import com.example.session02.service.ITaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {
    @Autowired
    private ITaskService taskService;

    @GetMapping
    public ResponseEntity<List<Task>> findAllTasks(@RequestParam(required = false) String search) {
        List<Task> tasks = taskService.findAll();
        if (search != null && !search.isEmpty()) {
            tasks = tasks.stream()
                    .filter(task -> task.getTitle().toLowerCase()
                            .contains(search.toLowerCase())).toList();
//            List<Task> listResult = new ArrayList<>();
//            for (Task task : tasks) {
//                if (task.getTitle().toLowerCase().contains(search.toLowerCase())) {
//                    listResult.add(task);
//                }
//            }
//            tasks = listResult;
        }
        return new ResponseEntity<>(tasks, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task request){
        Task task = taskService.addTask(request);
        if (task == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST); // 400
        }
        return new ResponseEntity<>(task, HttpStatus.CREATED); // 201
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Integer id, @RequestBody Task request){
        Task task = taskService.updateTask(id, request);
        if (task == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // 404
        }
        return new ResponseEntity<>(task, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Task> deleteTask(@PathVariable Integer id){
        Task task = taskService.deleteTask(id);
        if (task == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // 404
        }
        return new ResponseEntity<>(task, HttpStatus.NO_CONTENT); // 204
    }
}
