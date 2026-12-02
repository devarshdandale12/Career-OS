package com.devarsh.careeros.service.impl;

import com.devarsh.careeros.dto.WorkExperienceRequest;
import com.devarsh.careeros.dto.WorkExperienceResponse;
import com.devarsh.careeros.entity.Profile;
import com.devarsh.careeros.entity.WorkExperience;
import com.devarsh.careeros.exception.BadRequestException;
import com.devarsh.careeros.exception.ResourceNotFoundException;
import com.devarsh.careeros.repository.WorkExperienceRepository;
import com.devarsh.careeros.security.CurrentUserService;
import com.devarsh.careeros.service.WorkExperienceService;
import com.devarsh.careeros.util.TextUtil;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class WorkExperienceServiceImpl implements WorkExperienceService {

    private final WorkExperienceRepository workExperienceRepository;
    private final CurrentUserService currentUserService;

    public WorkExperienceServiceImpl(WorkExperienceRepository workExperienceRepository, CurrentUserService currentUserService){
        this.workExperienceRepository = workExperienceRepository;
        this.currentUserService = currentUserService;

    }

    @Override
    public List<WorkExperienceResponse> getMyWorkExperiences() {
        Profile profile = currentUserService.getCurrentProfile();

        List<WorkExperience> items = workExperienceRepository.findByProfileIdOrderByStartDateDesc(profile.getId());

        List<WorkExperienceResponse> result = new ArrayList<>();
        for (WorkExperience item : items){
            result.add(toResponse(item));
        }
        return result;
    }

    @Override
    public WorkExperienceResponse addWorkExperience(WorkExperienceRequest request) {
        checkDates(request);
        Profile profile = currentUserService.getCurrentProfile();

        WorkExperience workExperience = new WorkExperience();
        workExperience.setProfile(profile);
        copyFields(request, workExperience);

        WorkExperience saved = workExperienceRepository.save(workExperience);
        return toResponse(saved);
    }


    @Override
    public WorkExperienceResponse updateWorkExperience(Long id, WorkExperienceRequest request) {
        checkDates(request);
        WorkExperience workExperience = findMyWorkExperience(id);
        copyFields(request, workExperience);

        WorkExperience saved = workExperienceRepository.save(workExperience);
        return toResponse(saved);
    }

    @Override
    public void deleteWorkExperience(Long id) {
        WorkExperience workExperience = findMyWorkExperience(id);
        workExperienceRepository.delete(workExperience);
    }

    // The ownership check : only finds the entry if it belongs to My profile
    private WorkExperience findMyWorkExperience(Long id){
        Profile profile = currentUserService.getCurrentProfile();

        return workExperienceRepository.findByIdAndProfileId(id, profile.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Work experience not found"));
    }

    // Business rule: the end date can not come before start date
    private void checkDates(WorkExperienceRequest request){
        if (request.endDate() != null && request.endDate().isBefore(request.startDate())){
            throw new BadRequestException("End date can not be before start date");
        }
    }

    // Copies the cleaned request values into the entity
    private void copyFields(WorkExperienceRequest request, WorkExperience workExperience){

        workExperience.setCompanyName(request.companyName().trim());
        workExperience.setJobTitle(request.jobTitle().trim());
        workExperience.setEmploymentType(request.employmentType());
        workExperience.setLocation(TextUtil.cleanOrNull(request.location()));
        workExperience.setStartDate(request.startDate());
        workExperience.setEndDate(request.endDate());
        workExperience.setDescription(TextUtil.cleanOrNull(request.description()));
    }

    private WorkExperienceResponse toResponse(WorkExperience workExperience){
        return new WorkExperienceResponse(
                workExperience.getId(),
                workExperience.getCompanyName(),
                workExperience.getJobTitle(),
                workExperience.getEmploymentType(),
                workExperience.getLocation(),
                workExperience.getStartDate(),
                workExperience.getEndDate(),
                workExperience.getDescription()
        );
    }
}
