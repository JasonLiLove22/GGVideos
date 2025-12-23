package com.gg.ggvideo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.File;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${ggvideo.upload-path}")
    private String uploadPath;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Ensure path ends with separator
        String baseDir = uploadPath.endsWith("/") || uploadPath.endsWith("\\") ? uploadPath : uploadPath + File.separator;
        
        // Use "file:" prefix to map to local file system
        String location = "file:" + baseDir;

        registry.addResourceHandler("/videos/**")
                .addResourceLocations(location);
        
        registry.addResourceHandler("/avatars/**")
                .addResourceLocations(location + "avatars/");

        registry.addResourceHandler("/covers/**")
                .addResourceLocations(location + "covers/");
    }
}
