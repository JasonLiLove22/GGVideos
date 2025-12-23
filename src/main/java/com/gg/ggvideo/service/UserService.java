package com.gg.ggvideo.service;

import com.gg.ggvideo.domain.User;
import com.gg.ggvideo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Value("${ggvideo.upload-path}")
    private String uploadPath;

    public User register(String username, String password, String email) {
        if (userRepository.findByUsername(username) != null) {
            throw new RuntimeException("Username '" + username + "' already exists.");
        }

        User newUser = new User();
        newUser.setUsername(username);
        newUser.setPassword(passwordEncoder.encode(password));
        newUser.setEmail(email);
        newUser.setCreateTime(LocalDateTime.now());
        newUser.setUpdateTime(LocalDateTime.now());

        return userRepository.save(newUser);
    }

    public User login(String username, String password) {
        User user = userRepository.findByUsername(username);
        if (user == null) {
            throw new RuntimeException("User not found.");
        }
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid password.");
        }
        return user;
    }

    public User updateUser(Long userId, String newUsername, String newPassword, MultipartFile avatarFile) throws IOException {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

        if (newUsername != null && !newUsername.isEmpty()) {
            user.setUsername(newUsername);
        }

        if (newPassword != null && !newPassword.isEmpty()) {
            user.setPassword(passwordEncoder.encode(newPassword));
        }

        if (avatarFile != null && !avatarFile.isEmpty()) {
            String baseDir = uploadPath.endsWith("/") || uploadPath.endsWith("\\") ? uploadPath : uploadPath + File.separator;
            String avatarDir = baseDir + "avatars/";
            
            File dir = new File(avatarDir);
            if (!dir.exists()) dir.mkdirs();

            String originalFilename = avatarFile.getOriginalFilename();
            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            String newFilename = UUID.randomUUID().toString() + extension;

            Path filePath = Paths.get(avatarDir + newFilename);
            Files.write(filePath, avatarFile.getBytes());

            user.setAvatar("/avatars/" + newFilename);
        }

        user.setUpdateTime(LocalDateTime.now());
        return userRepository.save(user);
    }
    
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }
}
