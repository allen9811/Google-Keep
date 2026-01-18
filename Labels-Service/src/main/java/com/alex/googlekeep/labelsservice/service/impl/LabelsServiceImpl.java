package com.alex.googlekeep.labelsservice.service.impl;

import com.alex.googlekeep.labelsservice.dto.LabelRequest;
import com.alex.googlekeep.labelsservice.dto.LabelResponse;
import com.alex.googlekeep.labelsservice.entity.Label;
import com.alex.googlekeep.labelsservice.repository.LabelsRepository;
import com.alex.googlekeep.labelsservice.service.LabelsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LabelsServiceImpl implements LabelsService {

    private final LabelsRepository labelsRepository;

    @Override
    public List<LabelResponse> getLabelsByUsername(String username) {
        return labelsRepository.findByUsername(username)
                .stream()
                .map(label -> new LabelResponse(label.getId(), label.getName(), label.getCreatedAt()))
                .toList();
    }

    @Override
    public LabelResponse createLabel(LabelRequest labelRequest, String username) {
        Label label = new Label(labelRequest.name(), username);
        label = labelsRepository.save(label);
        return new LabelResponse(label.getId(), label.getName(), label.getCreatedAt());
    }

    @Override
    public LabelResponse updateLabelById(Long id, LabelRequest labelRequest) {
        Label label = labelsRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Label with id doesn't exist"));

        label = labelsRepository.save(label);

        return new LabelResponse(label.getId(), label.getName(), label.getCreatedAt());
    }

    @Override
    public void deleteLabel(Long id) {
        Label label = labelsRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Label with id doesn't exist"));

        labelsRepository.delete(label);
    }
}
