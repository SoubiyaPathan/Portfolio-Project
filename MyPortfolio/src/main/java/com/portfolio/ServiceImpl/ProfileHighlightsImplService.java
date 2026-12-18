package com.portfolio.ServiceImpl;

import com.portfolio.dto.ProfileHighlightsDTO;
import com.portfolio.entity.PersonalInfo;
import com.portfolio.entity.ProfileHighlights;
import com.portfolio.mapper.ProfileHighlightsMapper;
import com.portfolio.repository.PersonalInfoRepository;
import com.portfolio.repository.ProfileHighlightRepository;
import com.portfolio.service.ProfileHighlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProfileHighlightsImplService implements ProfileHighlightService {

    @Autowired
    private ProfileHighlightRepository profileHighlightRepository;

    @Autowired
    private PersonalInfoRepository personalInfoRepository;

    @Override
    public List<ProfileHighlightsDTO> getAllProfileHighlights() {

        return profileHighlightRepository.findAll()
                .stream()
                .map(ProfileHighlightsMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ProfileHighlightsDTO> getProfileHighlightsById(Long id) {
        return profileHighlightRepository.findById(id)
                .map(ProfileHighlightsMapper::toDTO);
    }

    @Override
    public ProfileHighlightsDTO saveProfileHighlights(ProfileHighlightsDTO profileHighlightsDTO ) {

        if(profileHighlightsDTO.getPersonalInfoId() == null){
            throw new IllegalArgumentException("Personal information ID is required");
        }

        PersonalInfo personalInfo = personalInfoRepository.findById(profileHighlightsDTO.getPersonalInfoId())
                .orElseThrow(()-> new RuntimeException("Personal information is not found"));

        ProfileHighlights profileHighlights = ProfileHighlightsMapper.toEntity(profileHighlightsDTO,personalInfo);

        ProfileHighlights saved = profileHighlightRepository.save(profileHighlights);

        return ProfileHighlightsMapper.toDTO(saved);
    }

    @Override
    public ProfileHighlightsDTO updateProfileHighlights(Long id, ProfileHighlightsDTO updateProfileHighlightsDto) {

        ProfileHighlights existingProfileHightlights = profileHighlightRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profile Highlights not found"));

        existingProfileHightlights.setHighlightTitle(updateProfileHighlightsDto.getHighlightTitle());
        existingProfileHightlights.setDescription(updateProfileHighlightsDto.getDescription());
        existingProfileHightlights.setCategory(updateProfileHighlightsDto.getCategory());
        existingProfileHightlights.setDisplayOrder(updateProfileHighlightsDto.getDisplayOrder());

        if(updateProfileHighlightsDto.getPersonalInfoId() == null){
            PersonalInfo personalInfo = personalInfoRepository.findById(updateProfileHighlightsDto.getPersonalInfoId())
                    .orElseThrow(()-> new RuntimeException("Personal information is not found"));

            existingProfileHightlights.setPersonalInfo(personalInfo);
        }

        ProfileHighlights updated = profileHighlightRepository.save(existingProfileHightlights);

        return ProfileHighlightsMapper.toDTO(updated);
    }

    @Override
    public void deleteProfileHighlights(Long id) {
        if(!profileHighlightRepository.existsById(id)){
            throw new RuntimeException("Profile Highlights not found");
        }
        profileHighlightRepository.deleteById(id);
    }
}
