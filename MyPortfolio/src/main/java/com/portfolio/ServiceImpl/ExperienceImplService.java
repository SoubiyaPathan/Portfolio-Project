
package com.portfolio.ServiceImpl;

import com.portfolio.dto.ExperienceDTO;
import com.portfolio.entity.Experience;
import com.portfolio.entity.PersonalInfo;
import com.portfolio.mapper.ExperienceMapper;
import com.portfolio.repository.ExperienceRepository;
import com.portfolio.repository.ExperienceRepository;
import com.portfolio.repository.PersonalInfoRepository;
import com.portfolio.service.ExperienceService;
import com.portfolio.service.ExperienceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ExperienceImplService implements ExperienceService {

    @Autowired
    private ExperienceRepository experienceRepository;

    @Autowired
    private PersonalInfoRepository personalInfoRepository;

    @Override
    public List<ExperienceDTO> getAllExperience() {
        return experienceRepository.findAll()
                .stream()
                .map(ExperienceMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ExperienceDTO> getExperienceById(Long id) {
        
        return experienceRepository.findById(id)
                .map(ExperienceMapper::toDTO);
    }

    @Override
    public ExperienceDTO saveExperienceDetails(ExperienceDTO experienceDTO) {

        if (experienceDTO.getPersonalInfoId() == null) {
            throw new IllegalArgumentException("Personal information ID is required");
        }

        PersonalInfo personalInfo = personalInfoRepository.findById(experienceDTO.getPersonalInfoId())
                .orElseThrow(() -> new RuntimeException("Personal information not found"));

        Experience experience = ExperienceMapper.toEntity(experienceDTO, personalInfo);

        Experience savedExperience = experienceRepository.save(experience);

        return ExperienceMapper.toDTO(savedExperience);
    }

    @Override
    public ExperienceDTO updaExperienceDTOteExperienceDetails(Long id, ExperienceDTO updateExperienceDto) {

        Experience existingExperience = experienceRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Experience not found"));

        existingExperience.setCompanyName(updateExperienceDto.getCompanyName());
        existingExperience.setJobTitle(updateExperienceDto.getJobTitle());
        existingExperience.setClientName(updateExperienceDto.getClientName());
        existingExperience.setEmploymentType(updateExperienceDto.getEmploymentType());
        existingExperience.setStartDate(updateExperienceDto.getStartDate());
        existingExperience.setEndDate(updateExperienceDto.getEndDate());
        existingExperience.setIsCurrent(updateExperienceDto.getIsCurrent());
        existingExperience.setLocation(updateExperienceDto.getLocation());

        if(updateExperienceDto.getPersonalInfoId() != null){
            PersonalInfo personalInfo = personalInfoRepository.findById(updateExperienceDto.getPersonalInfoId())
                    .orElseThrow(() -> new RuntimeException("Personal information not found"));
            existingExperience.setPersonalInfo(personalInfo);
        }

        Experience updatedExperience =
                experienceRepository.save(existingExperience);

        return ExperienceMapper.toDTO(updatedExperience);

    }

    @Override
    public void deleteExperienceDetails(Long id) {

        if (!experienceRepository.existsById(id)) {
            throw new RuntimeException("Experience not found");
        }

        experienceRepository.deleteById(id);
    }
}
