package com.devarsh.careeros.repository;

import com.devarsh.careeros.entity.WorkExperience;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WorkExperienceRepository extends JpaRepository<WorkExperience, Long> {

    List<WorkExperience> findByProfileIdOrderByStartDateDesc(Long profileId);

    Optional<WorkExperience> findByIdAndProfileId(Long id, Long profileId);
}
