package com.devarsh.careeros.controller;


import com.devarsh.careeros.dto.WorkExperienceRequest;
import com.devarsh.careeros.dto.WorkExperienceResponse;
import com.devarsh.careeros.service.WorkExperienceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/work-experiences")
public class WorkExperienceController {

    private final WorkExperienceService workExperienceService;

    public WorkExperienceController(WorkExperienceService workExperienceService){
        this.workExperienceService = workExperienceService;
    }

    @GetMapping
    public List<WorkExperienceResponse> getMyWorkExperiences(){
        return workExperienceService.getMyWorkExperiences();
    }

    @PostMapping
    public ResponseEntity<WorkExperienceResponse> addWorkExperience(
            @Valid @RequestBody WorkExperienceRequest request){
        WorkExperienceResponse created = workExperienceService.addWorkExperience(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public WorkExperienceResponse updateWorkExperience(
            @PathVariable("id") Long id,
            @Valid @RequestBody WorkExperienceRequest request){
        return workExperienceService.updateWorkExperience(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkExperience(@PathVariable("id") Long id){
        workExperienceService.deleteWorkExperience(id);
        return ResponseEntity.noContent().build();
    }
}
