package com.alex.googlekeep.notesservice.client;

import com.alex.googlekeep.notesservice.dto.MediaResponse;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

import java.util.List;

public interface MediaClient {

    List<MediaResponse> savesImages(List<String> images);

}
