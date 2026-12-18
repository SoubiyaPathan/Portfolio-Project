package com.portfolio.service;


import com.portfolio.dto.PersonalInfoDTO;
import java.util.List;
import java.util.Optional;

public interface PersonalInfoService {

    // Get all personal information
    List<PersonalInfoDTO> getAllPersonalInfo();

    // Get personal information by ID
    Optional<PersonalInfoDTO> getPersonalInfoById(Long id);

    // Save personal information
    PersonalInfoDTO savePersonalInfo(PersonalInfoDTO personalInfoDTO);

    // Update personal information
    PersonalInfoDTO updatePersonalInfo(Long id, PersonalInfoDTO personalInfoDTO);

    // Delete personal information
    void deletePersonalInfo(Long id);
}
