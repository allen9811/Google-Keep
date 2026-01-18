package com.alex.googlekeep.mediaservice.repository;

import com.alex.googlekeep.mediaservice.entity.Media;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MediaRepository extends JpaRepository<Media, Long> {
    Optional<Media> findByImagePath(String imagePath);

    Optional<Media> findByIdAndUsername(Long id, String username);
}
