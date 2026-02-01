package com.example.session02.controller;

import com.example.session02.model.entity.User;
import com.example.session02.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    @Autowired
    private IUserService userService;

    @GetMapping
    public ResponseEntity<List<User>> findAllUsers(@RequestParam(required = false) String name) {
        List<User> users = userService.findAll();
        if (name != null && !name.isEmpty()) {
            users = users.stream()
                    .filter(user -> user.getUsername().toLowerCase()
                            .contains(name.toLowerCase()))
                    .toList();
//            List<User> list = new ArrayList<>();
//            for (User user : users) {
//                if (user.getUsername().toLowerCase().contains(name.toLowerCase())) {
//                    list.add(user);
//                }
//            }
//            users = list;
        }
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    //GET /users/{id}      : tìm kiếm user theo id
    @GetMapping("/{id}")
    public ResponseEntity<User> findById(@PathVariable Integer id) {
        User user = userService.findById(id);
        if (user == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // 404
        }
        return new ResponseEntity<>(user, HttpStatus.OK); // 200
    }

    //POST /users          : tạo user mới
    @PostMapping
    public ResponseEntity<User> save(@RequestBody User request) {
        User user = userService.addUser(request);
        if (user == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST); // 400
        }
        return new ResponseEntity<>(user, HttpStatus.CREATED); // 201
    }

    //PUT /users/{id}       : cập nhật thông tin user
    @PutMapping("/{id}")
    public ResponseEntity<User> update(@RequestBody User request, @PathVariable Integer id) {
        User user = userService.updateUser(request, id);
        if (user == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // 404
        }
        return new ResponseEntity<>(user, HttpStatus.OK); // 200
    }
    //DELETE /users/{id}: Xóa user theo id
    @DeleteMapping("/{id}")
    public ResponseEntity<User> delete(@PathVariable Integer id) {
        User user = userService.deleteById(id);
        if (user == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND); // 404
        }
        return new ResponseEntity<>(user, HttpStatus.NO_CONTENT); // 204
    }
}
