package com.portfolio.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class ContactMessagesDTO {

    private Long id;
    private String visitorName;
    private String visitorEmail;
    private String subject;
    private String message;
    private LocalDateTime createdAt;
    private Boolean isRead;
}