package com.gg.ggvideo.repository;

import com.gg.ggvideo.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByUsername(String username);
    
    // Find users whose username contains the query string (case insensitive is better usually, but let's stick to simple first)
    List<User> findByUsernameContaining(String username);

}
