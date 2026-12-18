package com.portfolio.repository;

import com.portfolio.entity.Experience;
import com.portfolio.entity.ProfileHighlights;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileHighlightRepository extends JpaRepository<ProfileHighlights,Long> {
}
