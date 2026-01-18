package com.alex.googlekeep.notesservice.client.impl;

import com.alex.googlekeep.notesservice.client.MediaClient;
import com.alex.googlekeep.notesservice.common.exception.MediaServiceUnavailableException;
import com.alex.googlekeep.notesservice.dto.MediaResponse;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;


import java.util.List;

@Component
public class MediaClientImpl implements MediaClient {

    private final RestClient restClient;

    public MediaClientImpl(RestClient.Builder builder) {
        this.restClient = builder.baseUrl("lb://MediaService").build();
    }

    public List<MediaResponse> savesImages(List<String> images) {

        try {
            return restClient.post()
                    .uri("/api/media")
                    .body(images)
                    .exchange((request, response) -> {
                        HttpStatusCode httpStatusCode = response.getStatusCode();

                        if(httpStatusCode.is2xxSuccessful()) {
                            return response.bodyTo(new ParameterizedTypeReference<List<MediaResponse>>() {});
                        }

                        String error = response.bodyTo(String.class);
                        throw new IllegalStateException("Media Service error. Status: " + httpStatusCode.value() + "body: " + error);
                    });
        } catch (ResourceAccessException exception) {
            throw new MediaServiceUnavailableException("Media Service unavailable", exception);
        }

    }

}
