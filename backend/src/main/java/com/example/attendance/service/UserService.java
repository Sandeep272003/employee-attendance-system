package com.example.attendance.service;

import com.example.attendance.model.User;
import com.example.attendance.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepo;
    public UserService(UserRepository userRepo){this.userRepo = userRepo;}
    public Optional<User> findByUsername(String username){ return userRepo.findByUsername(username); }
    public User save(User u){ return userRepo.save(u); }
}
