package com.portfolio.service;


import com.portfolio.dto.ExperienceDTO;
import com.portfolio.entity.Education;
import com.portfolio.entity.Experience;

import java.util.List;
import java.util.Optional;

public interface ExperienceService {


    List<ExperienceDTO> getAllExperience();

    Optional<ExperienceDTO> getExperienceById(Long id);

    ExperienceDTO saveExperienceDetails(ExperienceDTO experienceDto);

    ExperienceDTO updaExperienceDTOteExperienceDetails(Long id, ExperienceDTO experienceDto);

    void deleteExperienceDetails(Long id);
}
