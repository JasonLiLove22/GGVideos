package com.gg.ggvideo.repository;

import com.gg.ggvideo.domain.Video;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VideoRepository extends JpaRepository<Video, Long> {
    
    // Search by title OR description
    List<Video> findByTitleContainingOrDescriptionContaining(String title, String description);
    
    // Find videos uploaded by specific users
    List<Video> findByUploaderIdIn(List<Long> uploaderIds);
}
