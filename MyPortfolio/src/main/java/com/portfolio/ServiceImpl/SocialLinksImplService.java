package com.portfolio.ServiceImpl;

import com.portfolio.dto.SocialLinksDTO;
import com.portfolio.entity.SocialLinks;
import com.portfolio.entity.PersonalInfo;
import com.portfolio.entity.SocialLinks;
import com.portfolio.mapper.SocialLinksMapper;
import com.portfolio.repository.CertificateRepository;
import com.portfolio.repository.PersonalInfoRepository;
import com.portfolio.repository.SocialLinksRepository;
import com.portfolio.service.CertificatesService;
import com.portfolio.service.SocialLinksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SocialLinksImplService implements SocialLinksService {

    @Autowired
    private SocialLinksRepository socialLinksRepository;

    @Autowired
    private PersonalInfoRepository personalInfoRepository;

    @Override
    public List<SocialLinksDTO> getAllSocialLinks() {

        return socialLinksRepository.findAll()
                .stream()
                .map(SocialLinksMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<SocialLinksDTO> getSocialLinksById(Long id) {
        return socialLinksRepository.findById(id)
                .map(SocialLinksMapper::toDTO);
    }

    @Override
    public SocialLinksDTO saveSocialLinks(SocialLinksDTO socialLinksDTO ) {

        if(socialLinksDTO.getPersonalInfoId() == null){
            throw new IllegalArgumentException("Personal Id is Required");
        }

        PersonalInfo personalInfo = personalInfoRepository.findById(socialLinksDTO.getPersonalInfoId())
                .orElseThrow(()-> new RuntimeException("Personal information is not found"));

        SocialLinks socialLinks = SocialLinksMapper.toEntity(socialLinksDTO, personalInfo);

        SocialLinks saved = socialLinksRepository.save(socialLinks);

        return SocialLinksMapper.toDTO(saved);

    }

    @Override
    public SocialLinksDTO updateSocialLinks(Long id, SocialLinksDTO dto) {

        SocialLinks existingSocialLinks = socialLinksRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Social-Links  not found"));

        existingSocialLinks.setPlatformName(dto.getPlatformName());
        existingSocialLinks.setProfileUrl(dto.getProfileUrl());
        existingSocialLinks.setDisplayOrder(dto.getDisplayOrder());

        if(dto.getPersonalInfoId() != null){
            PersonalInfo personalInfo = personalInfoRepository.findById(dto.getPersonalInfoId()).
                    orElseThrow(()->new RuntimeException("Personal Info not found"));

            existingSocialLinks.setPersonalInfo(personalInfo);
        }

        SocialLinks updated = socialLinksRepository.save(existingSocialLinks);

        return SocialLinksMapper.toDTO(updated);

    }

    @Override
    public void deleteSocialLInks(Long id) {
        if(!socialLinksRepository.existsById(id)){
            throw new RuntimeException("SocialLinks not found");
        }
        socialLinksRepository.deleteById(id);
    }
}
