package com.gg.ggvideo.dto;

import java.time.LocalDateTime;

public class CommentDto {
    private Long id;
    private String content;
    private LocalDateTime createTime;
    
    // User info
    private Long userId;
    private String username;
    private String avatar;

    // Constructors, Getters, Setters
    public CommentDto(Long id, String content, LocalDateTime createTime, Long userId, String username, String avatar) {
        this.id = id;
        this.content = content;
        this.createTime = createTime;
        this.userId = userId;
        this.username = username;
        this.avatar = avatar;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getAvatar() { return avatar; }
    public void setAvatar(String avatar) { this.avatar = avatar; }
}
