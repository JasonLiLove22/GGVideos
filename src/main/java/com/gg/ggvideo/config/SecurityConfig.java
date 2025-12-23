package com.gg.ggvideo.config;

import org.springframework.boot.autoconfigure.security.servlet.PathRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    public SecurityConfig() {
        System.out.println("SecurityConfig initialized!");
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                // 1. Allow Static Resources (Images, CSS, JS in src/main/resources/static)
                .requestMatchers(PathRequest.toStaticResources().atCommonLocations()).permitAll()
                .requestMatchers("/*.png", "/*.jpg", "/*.jpeg", "/*.svg", "/*.ico").permitAll() // Allow image files in root
                
                // 2. Allow Home Page
                .requestMatchers("/", "/index.html", "/error").permitAll()
                
                // 3. Allow APIs
                .requestMatchers("/api/users/**").permitAll()
                .requestMatchers("/api/videos/**").permitAll()
                .requestMatchers("/api/comments/**").permitAll()
                
                // 4. Allow Uploaded Files (D:/ggvideo_uploads/...)
                .requestMatchers("/videos/**", "/avatars/**", "/covers/**").permitAll()
                
                // 5. Everything else requires login
                .anyRequest().authenticated()
            );
        
        return http.build();
    }
}
