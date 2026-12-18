
package com.portfolio.ServiceImpl;

import com.portfolio.dto.ExperienceResponsibilitiesDTO;
import com.portfolio.entity.Experience;
import com.portfolio.entity.ExperienceResponsibility;
import com.portfolio.mapper.ExperienceResponsibilitiesMapper;
import com.portfolio.repository.ExperienceRepository;
import com.portfolio.repository.ExperienceResponsibilityRepository;
import com.portfolio.service.ExperienceResponsibilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ExperienceResponsibilityImplService implements ExperienceResponsibilityService {

    @Autowired
    private ExperienceResponsibilityRepository experienceResponsibilityRepository;

    @Autowired
    private ExperienceRepository experienceRepository;

    @Override
    public List<ExperienceResponsibilitiesDTO> getAllResponsibilities() {
        return experienceResponsibilityRepository.findAll()
                .stream()
                .map(ExperienceResponsibilitiesMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ExperienceResponsibilitiesDTO> getResponsibilityById(Long id) {
        
        return experienceResponsibilityRepository.findById(id)
                .map(ExperienceResponsibilitiesMapper::toDTO);
    }


    @Override
    public ExperienceResponsibilitiesDTO saveResponsibility(ExperienceResponsibilitiesDTO experienceResponsibilitiesDTO) {

        if(experienceResponsibilitiesDTO.getExperienceId() == null){
            throw new IllegalArgumentException("Experience ID is required");
        }

        Experience experience = experienceRepository.findById(experienceResponsibilitiesDTO.getExperienceId())
                .orElseThrow(() -> new RuntimeException("Experience not found"));

        ExperienceResponsibility responsibility =
                ExperienceResponsibilitiesMapper.toEntity(
                        experienceResponsibilitiesDTO, experience);

        ExperienceResponsibility saved = experienceResponsibilityRepository.save(responsibility);

        return ExperienceResponsibilitiesMapper.toDTO(saved);
    }

    @Override
    public ExperienceResponsibilitiesDTO updateResponsibility(Long id, ExperienceResponsibilitiesDTO updateResponsibilityDto) {

        ExperienceResponsibility existing = experienceResponsibilityRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Responsibility not found"));

        existing.setResponsibility(updateResponsibilityDto.getResponsibility());

        existing.setDisplayOrder(updateResponsibilityDto.getDisplayOrder());

        if (updateResponsibilityDto.getExperienceId() != null) {

            Experience experience = experienceRepository.findById(updateResponsibilityDto.getExperienceId())
                    .orElseThrow(() -> new RuntimeException("Experience not found"));

            existing.setExperience(experience);
        }

        ExperienceResponsibility updated = experienceResponsibilityRepository.save(existing);

        return ExperienceResponsibilitiesMapper.toDTO(updated);
    }

    @Override
    public void deleteResponsibility(Long id) {

        if (!experienceResponsibilityRepository.existsById(id)) {
            throw new RuntimeException("Responsibilities not found");
        }

        experienceResponsibilityRepository.deleteById(id);
    }
}
