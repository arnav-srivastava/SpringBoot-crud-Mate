package com.crudmate.springboot.springboot_crudmate.service;


import com.crudmate.springboot.springboot_crudmate.exception.ResourceNotFoundException;
import com.crudmate.springboot.springboot_crudmate.model.User;
import com.crudmate.springboot.springboot_crudmate.repository.UserRepository;
import org.springframework.stereotype.Service;


import java.util.List;


@Service
public class UserService {
    private final UserRepository userRepository;


    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public List<User> findAll() {
        return userRepository.findAll();
    }


    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + id));
    }


    public User create(User user) {
        return userRepository.save(user);
    }


    public User update(Long id, User updated) {
        User existing = findById(id);
        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        return userRepository.save(existing);
    }


    public void delete(Long id) {
        User existing = findById(id);
        userRepository.delete(existing);
    }
}
