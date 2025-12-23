package com.gg.ggvideo.controller;

import com.gg.ggvideo.domain.User;
import com.gg.ggvideo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody Map<String, String> payload) {
        String username = payload.get("username");
        String password = payload.get("password");
        String email = payload.get("email");

        User newUser = userService.register(username, password, email);
        newUser.setPassword(null);
        return newUser;
    }

    @PostMapping("/login")
    public User login(@RequestBody Map<String, String> payload) {
        String username = payload.get("username");
        String password = payload.get("password");

        User user = userService.login(username, password);
        user.setPassword(null);
        return user;
    }

    @PostMapping("/{id}/update")
    public User update(@PathVariable Long id,
                       @RequestParam(required = false) String username,
                       @RequestParam(required = false) String password,
                       @RequestParam(required = false) MultipartFile avatar) throws IOException {
        
        User updatedUser = userService.updateUser(id, username, password, avatar);
        updatedUser.setPassword(null);
        return updatedUser;
    }
    
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if(user != null) user.setPassword(null);
        return user;
    }
}
