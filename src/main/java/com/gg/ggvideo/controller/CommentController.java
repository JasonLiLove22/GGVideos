package com.gg.ggvideo.controller;

import com.gg.ggvideo.dto.CommentDto;
import com.gg.ggvideo.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @GetMapping("/video/{videoId}")
    public List<CommentDto> getComments(@PathVariable Long videoId) {
        return commentService.getCommentsByVideoId(videoId);
    }

    @PostMapping("/add")
    public CommentDto addComment(@RequestBody Map<String, Object> payload) {
        Long videoId = Long.valueOf(payload.get("videoId").toString());
        Long userId = Long.valueOf(payload.get("userId").toString());
        String content = payload.get("content").toString();
        
        return commentService.addComment(videoId, userId, content);
    }
}
