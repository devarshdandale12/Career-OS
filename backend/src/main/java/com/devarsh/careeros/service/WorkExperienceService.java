package com.devarsh.careeros.service;

import com.devarsh.careeros.dto.WorkExperienceRequest;
import com.devarsh.careeros.dto.WorkExperienceResponse;

import java.util.List;

public interface WorkExperienceService {

    List<WorkExperienceResponse> getMyWorkExperiences();

    WorkExperienceResponse addWorkExperience(WorkExperienceRequest request);

    WorkExperienceResponse updateWorkExperience(Long id, WorkExperienceRequest request);

    void deleteWorkExperience(Long id);
}
