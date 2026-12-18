package com.portfolio.repository;

import com.portfolio.entity.AdminUsers;
import com.portfolio.entity.Experience;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminUserRepository extends JpaRepository<AdminUsers,Long> {
}
