package com.portfolio.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class AdminUserDTO {
    private Long id;
    private String username;
    private String email;
    private LocalDateTime createdAt;
}