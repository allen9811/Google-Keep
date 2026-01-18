package com.alex.googlekeep.mediaservice.service.impl;

import com.alex.googlekeep.mediaservice.dto.UploadResponse;
import com.alex.googlekeep.mediaservice.entity.Media;
import com.alex.googlekeep.mediaservice.repository.MediaRepository;
import com.alex.googlekeep.mediaservice.service.MediaService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.*;

@Service
public class MediaServiceImpl implements MediaService {

    private final String baseDir;

    private final MediaRepository mediaRepository;

    public MediaServiceImpl(@Value("${app.images.root}") String baseDir, MediaRepository mediaRepository) {
        this.baseDir = baseDir;
        this.mediaRepository = mediaRepository;
    }

    public UploadResponse uploadImageToFileSystem(MultipartFile file) throws IOException {

        if(file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Empty file");
        }

        String contentType = file.getContentType();
        if(contentType == null || !contentType.startsWith("image/")) {
            throw new IllegalArgumentException("Only images allowed");
        }

        String extension = safeExtension(file.getOriginalFilename());
        String key = UUID.randomUUID() + extension;

        Path target = Paths.get(baseDir).toAbsolutePath().normalize()
                .resolve(key)
                .normalize();

        Files.createDirectories(target.getParent());

        try(InputStream in = file.getInputStream()) {
            Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
        }

        Media saved = mediaRepository.save(Media.builder()
                .username("Prueba")
                .imagePath(key)
                .build());

        return new UploadResponse(saved.getId(), saved.getImagePath());
    }

    public Resource getImageById(Long id) throws MalformedURLException {
        Media image = mediaRepository.findById(id).orElseThrow(() -> new IllegalStateException("Image doesn't exist"));
        Path target = Paths.get(baseDir).toAbsolutePath().normalize()
                .resolve(image.getImagePath())
                .normalize();

        return new UrlResource(target.toUri());
    }

//    public UploadResponse getImageById(Long id) {
//        Media media = mediaRepository.findById(id)
//                .orElseThrow(() -> new IllegalStateException("Image Not Found"));
//
//        return new UploadResponse(media.getId(), media.getImagePath());
//    }

    private String safeExtension(String originalName) {
        if (originalName == null) return "";
        int i = originalName.lastIndexOf('.');
        if (i < 0) return "";
        String ext = originalName.substring(i).toLowerCase(Locale.ROOT);
        return switch (ext) {
            case ".png", ".jpg", ".jpeg" -> ext;
            default -> "";
        };
    }

    public List<UploadResponse> uploadBase64Images(List<String> images, String username) throws IOException {

        if(images == null || images.isEmpty()) {
           return List.of();
        }

        List<UploadResponse> savedImages = new ArrayList<>();

        for(String image : images) {

            if(image.isBlank()) {
                continue;
            }

            String[] parts = image.split(",", 2);
            if(parts.length != 2) {
                throw new IllegalArgumentException("Invalid image");
            }

            String metadata = parts[0];
            String base64 = parts[1];

            if (!metadata.startsWith("data:image/") || !metadata.contains(";base64")) {
                throw new IllegalArgumentException("Only base64 images allowed");
            }

            String extension = getExtensionFromMetadata(metadata);

            byte[] bytes;
            try {
                bytes = Base64.getDecoder().decode(base64);
            } catch (IllegalArgumentException exception) {
                throw new IllegalArgumentException("Invalid base64 content");
            }

            String key = UUID.randomUUID() + extension;

            Path target = Paths.get(baseDir)
                    .toAbsolutePath()
                    .normalize()
                    .resolve(key);

            Files.createDirectories(target.getParent());
            Files.write(target, bytes);

            Media saved = mediaRepository.save(Media.builder()
                    .username(username)
                    .imagePath(key)
                    .build());

            savedImages.add(new UploadResponse(saved.getId(), saved.getImagePath()));

        }

        return savedImages;
    }

    public void deleteImageById(Long id, String username) {
        Media media = mediaRepository.findByIdAndUsername(id, username)
                .orElseThrow(() -> new IllegalStateException("Image doesn't exist"));

        mediaRepository.delete(media);
    }

    private String getExtensionFromMetadata(String metadata) {
        if(metadata.contains("jpg") || metadata.contains("jpeg")) return ".jpg";
        if(metadata.contains("png")) return ".png";
        if(metadata.contains("webp")) return ".webp";
        return ".img";
    }


}
