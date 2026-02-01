package com.example.session02.service;

import com.example.session02.model.entity.User;

import java.util.List;

public interface IUserService {
    List<User> findAll();
    User findById(Integer id);
    User addUser(User user);
    User updateUser(User user, Integer id);
    User deleteById(Integer id);
}
