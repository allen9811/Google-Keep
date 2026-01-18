package com.alex.googlekeep.mediaservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "MEDIA")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class Media {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    private String username;

    private String imagePath;

    private Instant uploadedAt;

}
