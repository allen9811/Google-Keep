package com.alex.googlekeep.notesservice.client;

import com.alex.googlekeep.notesservice.dto.LabelResponse;

import java.util.List;

public interface LabelClient {

    List<LabelResponse> getLabelsByUsername();

}
