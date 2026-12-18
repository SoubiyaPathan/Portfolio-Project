package com.portfolio.service;

import com.portfolio.dto.SocialLinksDTO;
import com.portfolio.entity.SocialLinks;
import com.portfolio.entity.SocialLinks;

import java.util.List;
import java.util.Optional;

public interface SocialLinksService {

    List<SocialLinksDTO> getAllSocialLinks();

    Optional<SocialLinksDTO> getSocialLinksById(Long id);

    SocialLinksDTO saveSocialLinks(SocialLinksDTO socialLinksDTO);

    SocialLinksDTO updateSocialLinks(Long id, SocialLinksDTO updateSocialLinksDto);

    void deleteSocialLInks(Long id);
}
