package com.portfolio.repository;

import com.portfolio.entity.ContactInfo;
import com.portfolio.entity.Experience;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactMessageRepository extends JpaRepository<ContactInfo,Long> {
}
