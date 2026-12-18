package com.portfolio.repository;

import com.portfolio.entity.Certifications;
import com.portfolio.entity.Experience;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CertificateRepository extends JpaRepository<Certifications,Long> {
}
