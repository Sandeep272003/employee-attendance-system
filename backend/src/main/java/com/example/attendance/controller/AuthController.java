package com.example.attendance.controller;

import com.example.attendance.model.User;
import com.example.attendance.service.UserService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;
    public AuthController(UserService userService){ this.userService = userService; }

    @PostMapping("/login")
    public Object login(@RequestBody Map<String,String> body){
        String username = body.get("username");
        String password = body.get("password");
        Optional<User> u = userService.findByUsername(username);
        if(u.isEmpty()) return Map.of("ok", false, "message", "User not found");
        if(!u.get().getPassword().equals(password)) return Map.of("ok", false, "message", "Invalid creds");
        return Map.of("ok", true, "user", u.get());
    }

    @PostMapping("/register")
    public Object register(@RequestBody User user){
        // basic register
        if(user.getRole() == null) user.setRole(com.example.attendance.model.Role.ROLE_EMPLOYEE);
        User saved = userService.save(user);
        return Map.of("ok", true, "user", saved);
    }
}
