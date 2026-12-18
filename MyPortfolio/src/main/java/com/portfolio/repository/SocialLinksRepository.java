package com.portfolio.repository;

import com.portfolio.entity.Experience;
import com.portfolio.entity.SocialLinks;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SocialLinksRepository extends JpaRepository<SocialLinks,Long> {
}
