
package com.portfolio.ServiceImpl;

import com.portfolio.dto.PersonalInfoDTO;
import com.portfolio.entity.PersonalInfo;
import com.portfolio.mapper.PersonalInfoMapper;
import com.portfolio.repository.PersonalInfoRepository;
import com.portfolio.service.PersonalInfoService;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PersonalInfoImplService implements PersonalInfoService {

    private final PersonalInfoRepository personalInfoRepository;

    public PersonalInfoImplService(PersonalInfoRepository personalInfoRepository) {
        this.personalInfoRepository = personalInfoRepository;
    }

    @Override
    public List<PersonalInfoDTO> getAllPersonalInfo() {
        return personalInfoRepository.findAll()
                .stream()
                .map(PersonalInfoMapper::toDTO)
                .collect(Collectors.toList());

    }

    @Override
    public Optional<PersonalInfoDTO> getPersonalInfoById(Long id) {
        return personalInfoRepository.findById(id)
                .map(PersonalInfoMapper::toDTO);
    }

    @Override
    public PersonalInfoDTO savePersonalInfo(PersonalInfoDTO personalInfoDTO) {
        PersonalInfo personalInfo =
                PersonalInfoMapper.toEntity(personalInfoDTO);

        PersonalInfo savedPersonalInfo =
                personalInfoRepository.save(personalInfo);

        return PersonalInfoMapper.toDTO(savedPersonalInfo);
    }

    @Override
    public PersonalInfoDTO updatePersonalInfo(Long id, PersonalInfoDTO personalInfoDTO) {

        PersonalInfo existingPersonalInfo =
                personalInfoRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Personal information not found"));

        existingPersonalInfo.setFullName(personalInfoDTO.getFullName());
        existingPersonalInfo.setEmail(personalInfoDTO.getEmail());
        existingPersonalInfo.setPhone(personalInfoDTO.getPhone());
        existingPersonalInfo.setDesignation(personalInfoDTO.getDesignation());
        existingPersonalInfo.setCareerObjective(personalInfoDTO.getCareerObjective());
        existingPersonalInfo.setProfileImage(personalInfoDTO.getProfileImage());
        existingPersonalInfo.setResumeUrl(personalInfoDTO.getResumeUrl());
        existingPersonalInfo.setLocation(personalInfoDTO.getLocation());
        existingPersonalInfo.setLinkedinUrl(personalInfoDTO.getLinkedinUrl());

        PersonalInfo updatedPersonalInfo =
                personalInfoRepository.save(existingPersonalInfo);

        return PersonalInfoMapper.toDTO(updatedPersonalInfo);
    }

    @Override
    public void deletePersonalInfo(Long id) {

        if (!personalInfoRepository.existsById(id)) {
            throw new RuntimeException("Personal information not found");
        }

        personalInfoRepository.deleteById(id);
    }
}
