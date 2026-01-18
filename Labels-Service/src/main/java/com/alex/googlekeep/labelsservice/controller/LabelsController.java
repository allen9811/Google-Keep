package com.alex.googlekeep.labelsservice.controller;

import com.alex.googlekeep.labelsservice.dto.LabelRequest;
import com.alex.googlekeep.labelsservice.dto.LabelResponse;
import com.alex.googlekeep.labelsservice.service.LabelsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@RestController
@RequestMapping("/api/labels")
@RequiredArgsConstructor
public class LabelsController {

    private final LabelsService labelsService;

    @GetMapping
    public ResponseEntity<List<LabelResponse>> getLabelsByUser(@AuthenticationPrincipal Jwt jwt) {
        return ResponseEntity.ok(labelsService.getLabelsByUsername(jwt.getClaimAsString("username")));
    }

    @PostMapping
    public ResponseEntity<LabelResponse> createLabel(@RequestBody LabelRequest labelRequest, @AuthenticationPrincipal Jwt jwt) {
        LabelResponse createdLabel = labelsService.createLabel(labelRequest, jwt.getClaimAsString("username"));
        return ResponseEntity.status(HttpStatus.CREATED).body(createdLabel);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LabelResponse> updateLabel(@PathVariable Long id, @RequestBody LabelRequest labelRequest) {
        return ResponseEntity.ok(labelsService.updateLabelById(id, labelRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLabel(@PathVariable Long id) {
        labelsService.deleteLabel(id);
        return ResponseEntity.noContent().build();
    }

}
