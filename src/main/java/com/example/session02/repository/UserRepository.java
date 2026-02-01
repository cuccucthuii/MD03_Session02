package com.example.session02.repository;

import com.example.session02.model.entity.User;

import java.util.ArrayList;
import java.util.List;

public class UserRepository {
    List<User> users = new ArrayList<>();

    public UserRepository() {
        User user01 = new User(1, "nguyen van a", "anv@gmail.com", "user");
        User user02 = new User(2, "nguyen van b", "bnv@gmail.com", "user");
        User user03 = new User(3, "nguyen van c", "cnv@gmail.com", "user");
        users.add(user01);
        users.add(user02);
        users.add(user03);
    }

    public List<User> findAll() {
        return users;
    }

    public User findById(int id) {
        return users.stream()
                .filter(user -> user.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public User save(User user) {
        users.add(user);
        return user;
    }

    public User save(User user, Integer id) {
        User exitingUser = findById(id);
        if (exitingUser == null) {
            return null;
        }
        exitingUser.setUsername(user.getUsername());
        exitingUser.setEmail(user.getEmail());
        exitingUser.setRole(user.getRole());
        return exitingUser;
    }
    public User deleteById(int id) {
        User exitingUser = findById(id);
        if (exitingUser == null) {
            return null;
        }
        users.remove(exitingUser);
        return exitingUser;
    }
}
