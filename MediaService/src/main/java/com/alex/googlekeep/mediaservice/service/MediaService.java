package com.alex.googlekeep.mediaservice.service;

import com.alex.googlekeep.mediaservice.dto.UploadResponse;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.List;

public interface MediaService {

    UploadResponse uploadImageToFileSystem(MultipartFile file) throws IOException;

//    UploadResponse getImageById(Long id);

    Resource getImageById(Long id) throws MalformedURLException;

    List<UploadResponse> uploadBase64Images(List<String> images, String username) throws IOException;

    void deleteImageById(Long id, String username);

}
