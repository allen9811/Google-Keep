package com.alex.googlekeep.labelsservice.repository;

import com.alex.googlekeep.labelsservice.dto.LabelResponse;
import com.alex.googlekeep.labelsservice.entity.Label;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LabelsRepository extends JpaRepository<Label, Long> {
    List<Label> findByUsername(String username);
}
