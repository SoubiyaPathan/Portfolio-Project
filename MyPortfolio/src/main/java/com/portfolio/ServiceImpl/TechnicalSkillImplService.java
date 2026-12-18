
package com.portfolio.ServiceImpl;

import com.portfolio.dto.TechnicalSkillDTO;
import com.portfolio.entity.PersonalInfo;
import com.portfolio.entity.TechnicalSkills;
import com.portfolio.mapper.EducationMapper;
import com.portfolio.mapper.TechnicalSkillsMapper;
import com.portfolio.repository.PersonalInfoRepository;
import com.portfolio.repository.TechnicalSkillRepository;
import com.portfolio.service.TechnicalSkillsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TechnicalSkillImplService implements TechnicalSkillsService {

    @Autowired
    private TechnicalSkillRepository technicalSkillRepository;

    @Autowired
    private PersonalInfoRepository personalInfoRepository;

    @Override
    public List<TechnicalSkillDTO> getAllTechnicalSkills() {
        return technicalSkillRepository.findAll()
                .stream()
                .map(TechnicalSkillsMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<TechnicalSkillDTO> getTechnicalSkillById(Long id) {
        
        return technicalSkillRepository.findById(id)
                .map(TechnicalSkillsMapper::toDTO);
    }


    @Override
    public TechnicalSkillDTO saveTechnicalSkillInfo(TechnicalSkillDTO technicalSkillDTO) {

        if(technicalSkillDTO.getPersonalInfoId() == null){
            throw new IllegalArgumentException("Personal information ID is required");
        }

        PersonalInfo personalInfo = personalInfoRepository.findById(technicalSkillDTO.getPersonalInfoId())
                .orElseThrow(() -> new RuntimeException("Personal information not found"));

        TechnicalSkills technicalSkills = TechnicalSkillsMapper.toEntity(
                        technicalSkillDTO, personalInfo);

        TechnicalSkills savedTechnicalSkill = technicalSkillRepository.save(technicalSkills);

        return TechnicalSkillsMapper.toDTO(savedTechnicalSkill);
    }

    @Override
    public TechnicalSkillDTO updateTechnicalSkill(Long id, TechnicalSkillDTO technicalSkillDTO) {

        TechnicalSkills existingSkill = technicalSkillRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Technical skill not found"));

        existingSkill.setSkillName(technicalSkillDTO.getSkillName());
        existingSkill.setCategory(technicalSkillDTO.getCategory());
        existingSkill.setProficiency(technicalSkillDTO.getProficiency());
        existingSkill.setDisplayOrder(technicalSkillDTO.getDisplayOrder());

        if (technicalSkillDTO.getPersonalInfoId() != null) {

            PersonalInfo personalInfo = personalInfoRepository
                    .findById(technicalSkillDTO.getPersonalInfoId())
                    .orElseThrow(() ->
                            new RuntimeException("Personal information not found"));

            existingSkill.setPersonalInfo(personalInfo);
        }
        TechnicalSkills updatedSkill =
                technicalSkillRepository.save(existingSkill);

        return TechnicalSkillsMapper.toDTO(updatedSkill);
    }

    @Override
    public void deleteTechnicalSkill(Long id) {

        if (!technicalSkillRepository.existsById(id)) {
            throw new RuntimeException("Personal information not found");
        }

        technicalSkillRepository.deleteById(id);
    }
}
