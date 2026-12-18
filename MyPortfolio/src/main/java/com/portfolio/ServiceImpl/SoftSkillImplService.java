
package com.portfolio.ServiceImpl;

import com.portfolio.dto.SoftSkillsDTO;
import com.portfolio.entity.PersonalInfo;
import com.portfolio.entity.SoftSkills;
import com.portfolio.mapper.SoftSkillsMapper;
import com.portfolio.repository.PersonalInfoRepository;
import com.portfolio.repository.SoftSkillRepository;
import com.portfolio.service.SoftSkillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SoftSkillImplService implements SoftSkillService {

    @Autowired
    private SoftSkillRepository softSkillRepository;

    @Autowired
    private PersonalInfoRepository personalInfoRepository;

    @Override
    public List<SoftSkillsDTO> getAllSoftSkills() {
        return softSkillRepository.findAll()
                .stream()
                .map(SoftSkillsMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<SoftSkillsDTO> getSoftSkillsById(Long id) {
        
        return softSkillRepository.findById(id)
                .map(SoftSkillsMapper::toDTO);
    }

    @Override
    public SoftSkillsDTO saveSoftSkills(SoftSkillsDTO softSkillsDTO) {
       // return softSkillRepository.save(softSkills);
        if (softSkillsDTO.getPersonalInfoId() == null) {
            throw new IllegalArgumentException(
                    "Personal information ID is required");
        }

        PersonalInfo personalInfo = personalInfoRepository.findById(softSkillsDTO.getPersonalInfoId())
                .orElseThrow(() -> new RuntimeException("Personal information not found"));

        SoftSkills softSkills = SoftSkillsMapper.toEntity(softSkillsDTO, personalInfo);

        SoftSkills savedSoftSkill = softSkillRepository.save(softSkills);

        return SoftSkillsMapper.toDTO(savedSoftSkill);
    }

    @Override
    public SoftSkillsDTO updateSoftSkillDetails(Long id, SoftSkillsDTO updatedSoftSkillsDto) {

        SoftSkills existingSoftSkill = softSkillRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Soft skill not found"));

        existingSoftSkill.setSkillName(updatedSoftSkillsDto.getSkillName());
        existingSoftSkill.setDescription(updatedSoftSkillsDto.getDescription());

        if (updatedSoftSkillsDto.getPersonalInfoId() != null) {

            PersonalInfo personalInfo = personalInfoRepository.findById(updatedSoftSkillsDto.getPersonalInfoId())
                    .orElseThrow(() -> new RuntimeException("Personal information not found"));

            existingSoftSkill.setPersonalInfo(personalInfo);
        }

        SoftSkills updatedSoftSkill = softSkillRepository.save(existingSoftSkill);

        return SoftSkillsMapper.toDTO(updatedSoftSkill);
    }


    @Override
    public void deleteSoftSkills(Long id) {

        if (!softSkillRepository.existsById(id)) {
            throw new RuntimeException("Personal information not found");
        }

        softSkillRepository.deleteById(id);
    }

}
