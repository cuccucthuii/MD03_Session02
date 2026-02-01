package com.example.session02.service.impl;

import com.example.session02.model.entity.User;
import com.example.session02.repository.UserRepository;
import com.example.session02.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IUserServiceImpl implements IUserService {
    private UserRepository userRepository;

    public IUserServiceImpl() {
        userRepository = new UserRepository();
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User findById(Integer id) {
        return userRepository.findById(id);
    }

    @Override
    public User addUser(User user) {
        User u = new User();
        u.setId(user.getId());
        u.setUsername(user.getUsername());
        u.setEmail(user.getEmail());
        u.setRole(user.getRole());
        return userRepository.save(u);
    }

    @Override
    public User updateUser(User user, Integer id) {
        User u = userRepository.findById(id);
        if(u == null){
            return null;
        }
        u.setUsername(user.getUsername());
        u.setEmail(user.getEmail());
        u.setRole(user.getRole());
        return u;
    }

    @Override
    public User deleteById(Integer id) {
        return userRepository.deleteById(id);
    }
}
