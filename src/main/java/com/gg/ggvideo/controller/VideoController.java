package com.gg.ggvideo.controller;

import com.gg.ggvideo.domain.Video;
import com.gg.ggvideo.service.VideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/videos")
public class VideoController {

    @Autowired
    private VideoService videoService;

    @PostMapping("/upload")
    public Video upload(@RequestParam("title") String title,
                        @RequestParam("description") String description,
                        @RequestParam("file") MultipartFile file,
                        @RequestParam(value = "cover", required = false) MultipartFile cover,
                        @RequestParam("uploaderId") Long uploaderId) throws IOException {
        
        return videoService.uploadVideo(title, description, file, cover, uploaderId);
    }

    @GetMapping
    public List<Video> getAllVideos() {
        return videoService.getAllVideos();
    }

    @GetMapping("/search")
    public List<Video> search(@RequestParam("q") String query) {
        return videoService.searchVideos(query);
    }
}
