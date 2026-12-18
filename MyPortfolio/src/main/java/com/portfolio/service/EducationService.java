package com.portfolio.service;


import com.portfolio.dto.EducationDTO;
import java.util.List;
import java.util.Optional;

public interface EducationService {


    List<EducationDTO> getAllEducation();

    // Get Education information by ID
    Optional<EducationDTO> getEducationById(Long id);

    // Save Education information
    EducationDTO saveEducationDetails(EducationDTO educationDTO);

    // Update Education information
    EducationDTO updateEducationDetails(Long id, EducationDTO educationDTO);

    // Delete Education information
    void deleteEducationDetails(Long id);
}
