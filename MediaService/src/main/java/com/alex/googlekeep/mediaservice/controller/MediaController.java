package com.alex.googlekeep.mediaservice.controller;

import com.alex.googlekeep.mediaservice.dto.UploadResponse;
import com.alex.googlekeep.mediaservice.service.MediaService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.MediaTypeFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.List;

@RestController
@RequestMapping("/api/media")
@RequiredArgsConstructor
public class MediaController {

    private final MediaService mediaService;

    @GetMapping("/{id}")
    public ResponseEntity<?> getImageById(@PathVariable Long id) throws MalformedURLException {

        Resource image = mediaService.getImageById(id);

        return ResponseEntity.ok()
                .contentType(MediaTypeFactory.getMediaType(image)
                        .orElse(MediaType.APPLICATION_OCTET_STREAM))
                .body(image);
    }

//    @GetMapping("/{id}")
//    public ResponseEntity<UploadResponse> getImageById(@PathVariable @NotNull Long id) {
//        return ResponseEntity.ok(mediaService.getImageById(id));
//    }

//    @PostMapping
//    public ResponseEntity<UploadResponse> uploadImage(@RequestParam("image")MultipartFile file) throws IOException {
//        return ResponseEntity.ok(mediaService.uploadImageToFileSystem(file));
//    }

    @PostMapping
    public ResponseEntity<List<UploadResponse>> uploadImage(@RequestBody List<String> listImages, @AuthenticationPrincipal Jwt jwt) throws IOException {
        return ResponseEntity.ok(mediaService.uploadBase64Images(listImages, jwt.getClaim("username")));
    }

    @PostMapping("/{id}/copy")
    public ResponseEntity<?> copyImage() {
        return null;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteImage(@PathVariable @Valid @NotNull Long id, @AuthenticationPrincipal Jwt jwt) {
        mediaService.deleteImageById(id, jwt.getClaim("username"));
        return ResponseEntity.noContent().build();
    }

}
