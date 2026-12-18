package com.portfolio.service;

import com.portfolio.dto.SoftSkillsDTO;
import com.portfolio.entity.SoftSkills;

import java.util.List;
import java.util.Optional;

public interface SoftSkillService {


    List<SoftSkillsDTO> getAllSoftSkills();

    // Get Education information by ID
    Optional<SoftSkillsDTO> getSoftSkillsById(Long id);

    // Save Education information
    SoftSkillsDTO saveSoftSkills(SoftSkillsDTO softSkillsDTO);

    // Update Education information
    SoftSkillsDTO updateSoftSkillDetails(Long id, SoftSkillsDTO softSkillsDTO);

    // Delete Education information
    void deleteSoftSkills(Long id);
}
