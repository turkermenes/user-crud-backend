package com.devenes.user_crud.service;

import com.devenes.user_crud.entity.User;
import com.devenes.user_crud.exception.UserNotFoundException;
import com.devenes.user_crud.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("Kullanici bulunamadi: " + id));
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public User updateUser(Long id, User user) {
        User temp = getUserById(id);
        temp.setName(user.getName());
        temp.setEmail(user.getEmail());
        temp.setAge(user.getAge());
        return userRepository.save(temp);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
