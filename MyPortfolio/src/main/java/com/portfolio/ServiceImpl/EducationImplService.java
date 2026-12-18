
package com.portfolio.ServiceImpl;

import com.portfolio.dto.EducationDTO;
import com.portfolio.entity.Education;
import com.portfolio.entity.PersonalInfo;
import com.portfolio.mapper.EducationMapper;
import com.portfolio.mapper.PersonalInfoMapper;
import com.portfolio.repository.EducationRepository;
import com.portfolio.repository.PersonalInfoRepository;
import com.portfolio.service.EducationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EducationImplService implements EducationService {

    @Autowired
    private  EducationRepository educationRepository;

    @Autowired
    private PersonalInfoRepository personalInfoRepository;

    @Override
    public List<EducationDTO> getAllEducation() {
        
        return educationRepository.findAll()
                .stream()
                //It converts every Education entity into an EducationDTO.
                //.map(education -> EducationMapper.toDTO(education))
                .map(EducationMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<EducationDTO> getEducationById(Long id) {
        
        return educationRepository.findById(id)
                .map(EducationMapper::toDTO);
    }

    @Override
    public EducationDTO saveEducationDetails(EducationDTO educationDTO) {

        if (educationDTO.getPersonalInfoId() == null) {
            throw new IllegalArgumentException(
                    "Personal information ID is required");
        }

        // Find PersonalInfo using the ID from DTO
        PersonalInfo personalInfo = personalInfoRepository
                .findById(educationDTO.getPersonalInfoId())
                .orElseThrow(() ->
                        new RuntimeException("Personal information not found"));

        // Convert DTO into Entity
        Education education =
                EducationMapper.toEntity(educationDTO, personalInfo);

        // Save entity in database
        Education savedEducation = educationRepository.save(education);

        // Convert saved entity into DTO
        return EducationMapper.toDTO(savedEducation);
    }


    @Override
    public EducationDTO updateEducationDetails(Long id, EducationDTO educationDTO) {

        Education existingEducation = educationRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Education record not found"));

        existingEducation.setInstitutionName(educationDTO.getInstitutionName());
        existingEducation.setQualification(educationDTO.getQualification());
        existingEducation.setSpecialization(educationDTO.getSpecialization());
        existingEducation.setStartYear(educationDTO.getStartYear());
        existingEducation.setEndYear(educationDTO.getEndYear());
        existingEducation.setLocation(educationDTO.getLocation());
        existingEducation.setScore(educationDTO.getScore());
        existingEducation.setScoreType(educationDTO.getScoreType());

        
        Education updatedEducation = educationRepository.save(existingEducation);

        return EducationMapper.toDTO(updatedEducation);
    }

    @Override
    public void deleteEducationDetails(Long id) {

        if (!educationRepository.existsById(id)) {
            throw new RuntimeException("Personal information not found");
        }

        educationRepository.deleteById(id);
    }
}
