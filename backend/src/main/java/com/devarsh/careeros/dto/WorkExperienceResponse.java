package com.devarsh.careeros.dto;

import com.devarsh.careeros.entity.EmploymentType;

import java.time.LocalDate;

public record WorkExperienceResponse(

        Long id,
        String companyName,
        String jobTitle,
        EmploymentType employmentType,
        String  location,
        LocalDate startDate,
        LocalDate endDate,
        String description
) {
}
