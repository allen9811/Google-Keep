package com.alex.googlekeep.labelsservice.service;

import com.alex.googlekeep.labelsservice.dto.LabelRequest;
import com.alex.googlekeep.labelsservice.dto.LabelResponse;
import com.alex.googlekeep.labelsservice.entity.Label;

import java.util.List;

public interface LabelsService {

    List<LabelResponse> getLabelsByUsername(String username);

    LabelResponse createLabel(LabelRequest labelRequest, String username);

    LabelResponse updateLabelById(Long id, LabelRequest labelRequest);

    void deleteLabel(Long id);

}
