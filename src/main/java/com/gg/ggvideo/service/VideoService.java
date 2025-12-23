package com.gg.ggvideo.service;

import com.gg.ggvideo.domain.User;
import com.gg.ggvideo.domain.Video;
import com.gg.ggvideo.repository.UserRepository;
import com.gg.ggvideo.repository.VideoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class VideoService {

    @Autowired
    private VideoRepository videoRepository;
    
    @Autowired
    private UserRepository userRepository;

    // Read path from application.properties
    @Value("${ggvideo.upload-path}")
    private String uploadPath;

    public Video uploadVideo(String title, String description, MultipartFile videoFile, MultipartFile coverFile, Long uploaderId) throws IOException {
        // Ensure path ends with separator
        String baseDir = uploadPath.endsWith("/") || uploadPath.endsWith("\\") ? uploadPath : uploadPath + File.separator;
        String coverDir = baseDir + "covers/";

        // 1. Save Video File
        File dir = new File(baseDir);
        if (!dir.exists()) dir.mkdirs();

        String originalVideoName = videoFile.getOriginalFilename();
        String videoExt = originalVideoName.substring(originalVideoName.lastIndexOf("."));
        String newVideoName = UUID.randomUUID().toString() + videoExt;
        Path videoPath = Paths.get(baseDir + newVideoName);
        Files.write(videoPath, videoFile.getBytes());

        // 2. Save Cover File (if provided)
        String coverUrl = null;
        if (coverFile != null && !coverFile.isEmpty()) {
            File coverDirFile = new File(coverDir);
            if (!coverDirFile.exists()) coverDirFile.mkdirs();

            String originalCoverName = coverFile.getOriginalFilename();
            String coverExt = originalCoverName.substring(originalCoverName.lastIndexOf("."));
            String newCoverName = UUID.randomUUID().toString() + coverExt;
            Path coverPath = Paths.get(coverDir + newCoverName);
            Files.write(coverPath, coverFile.getBytes());
            
            coverUrl = "/covers/" + newCoverName;
        }

        // 3. Save to DB
        Video video = new Video();
        video.setTitle(title);
        video.setDescription(description);
        video.setVideoUrl("/videos/" + newVideoName);
        video.setCoverUrl(coverUrl);
        video.setUploaderId(uploaderId);
        video.setCreateTime(LocalDateTime.now());

        return videoRepository.save(video);
    }
    
    public Video getVideoById(Long id) {
        return videoRepository.findById(id).orElse(null);
    }

    public List<Video> getAllVideos() {
        return videoRepository.findAll();
    }

    public List<Video> searchVideos(String query) {
        if (query == null || query.trim().isEmpty()) {
            return getAllVideos();
        }
        List<Video> contentMatches = videoRepository.findByTitleContainingOrDescriptionContaining(query, query);
        List<User> matchingUsers = userRepository.findByUsernameContaining(query);
        List<Long> userIds = matchingUsers.stream().map(User::getId).collect(Collectors.toList());
        List<Video> userMatches = new ArrayList<>();
        if (!userIds.isEmpty()) {
            userMatches = videoRepository.findByUploaderIdIn(userIds);
        }
        Set<Video> uniqueVideos = new HashSet<>();
        uniqueVideos.addAll(contentMatches);
        uniqueVideos.addAll(userMatches);
        return new ArrayList<>(uniqueVideos);
    }
}
