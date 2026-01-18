package com.alex.googlekeep.notesservice.dto;
import java.util.List;


public record AttachLabelRequest(List<Long> labelIds) {
}
