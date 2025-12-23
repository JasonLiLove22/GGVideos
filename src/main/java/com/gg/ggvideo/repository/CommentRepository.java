package com.gg.ggvideo.repository;

import com.gg.ggvideo.domain.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    // Find all comments for a specific video, ordered by time (newest first)
    List<Comment> findByVideoIdOrderByCreateTimeDesc(Long videoId);
}
