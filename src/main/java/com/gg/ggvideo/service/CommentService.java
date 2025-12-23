package com.gg.ggvideo.service;

import com.gg.ggvideo.domain.Comment;
import com.gg.ggvideo.domain.User;
import com.gg.ggvideo.dto.CommentDto;
import com.gg.ggvideo.repository.CommentRepository;
import com.gg.ggvideo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentService {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private UserRepository userRepository;

    public CommentDto addComment(Long videoId, Long userId, String content) {
        Comment comment = new Comment();
        comment.setVideoId(videoId);
        comment.setUserId(userId);
        comment.setContent(content);
        comment.setCreateTime(LocalDateTime.now());
        
        Comment saved = commentRepository.save(comment);
        
        // Fetch user info to return complete DTO
        User user = userRepository.findById(userId).orElse(new User());
        return new CommentDto(saved.getId(), saved.getContent(), saved.getCreateTime(), 
                              user.getId(), user.getUsername(), user.getAvatar());
    }

    public List<CommentDto> getCommentsByVideoId(Long videoId) {
        List<Comment> comments = commentRepository.findByVideoIdOrderByCreateTimeDesc(videoId);
        
        return comments.stream().map(c -> {
            User user = userRepository.findById(c.getUserId()).orElse(new User());
            // If user not found or has no avatar, use default
            String avatar = user.getAvatar() != null ? user.getAvatar() : "https://via.placeholder.com/40";
            String username = user.getUsername() != null ? user.getUsername() : "Unknown User";
            
            return new CommentDto(c.getId(), c.getContent(), c.getCreateTime(), 
                                  c.getUserId(), username, avatar);
        }).collect(Collectors.toList());
    }
}
