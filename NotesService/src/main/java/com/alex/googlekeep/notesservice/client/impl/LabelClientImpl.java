package com.alex.googlekeep.notesservice.client.impl;

import com.alex.googlekeep.notesservice.client.LabelClient;
import com.alex.googlekeep.notesservice.common.exception.LabelsServiceUnavailableException;
import com.alex.googlekeep.notesservice.common.exception.MediaServiceUnavailableException;
import com.alex.googlekeep.notesservice.dto.LabelResponse;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class LabelClientImpl implements LabelClient {

    private final RestClient restClient;

    public LabelClientImpl(RestClient.Builder builder) {
        this.restClient = builder.baseUrl("lb://LabelsService").build();
    }

    public List<LabelResponse> getLabelsByUsername() {
        try {
            return restClient.get()
                    .uri("/api/labels")
                    .exchange((request, response) -> {
                        HttpStatusCode httpStatusCode = response.getStatusCode();

                        if(httpStatusCode.is2xxSuccessful()) {
                            return response.bodyTo(new ParameterizedTypeReference<List<LabelResponse>>() {});
                        }

                        String error = response.bodyTo(String.class);
                        throw new IllegalStateException("Media Service error. Status: " + httpStatusCode.value() + "body: " + error);
                    });
        } catch (ResourceAccessException exception) {
            throw new LabelsServiceUnavailableException("Media Service unavailable");
        }
    }

}
