package com.portfolio.service;

import com.portfolio.dto.ProfileHighlightsDTO;
import com.portfolio.entity.Certifications;
import com.portfolio.entity.ProfileHighlights;

import java.util.List;
import java.util.Optional;

public interface ProfileHighlightService {

    List<ProfileHighlightsDTO> getAllProfileHighlights();

    Optional<ProfileHighlightsDTO> getProfileHighlightsById(Long id);

    ProfileHighlightsDTO saveProfileHighlights(ProfileHighlightsDTO profileHighlightsDTO);

    ProfileHighlightsDTO updateProfileHighlights(Long id, ProfileHighlightsDTO updateProfileHighlightsDTO);

    void deleteProfileHighlights(Long id);
}
