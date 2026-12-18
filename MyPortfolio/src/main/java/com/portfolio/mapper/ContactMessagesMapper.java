package com.portfolio.mapper;

import com.portfolio.dto.ContactMessagesDTO;
import com.portfolio.entity.ContactInfo;

public class ContactMessagesMapper {

    public static ContactMessagesDTO toDTO(ContactInfo entity) {

        if (entity == null) return null;

        ContactMessagesDTO dto = new ContactMessagesDTO();

        dto.setId(entity.getId());
        dto.setVisitorName(entity.getVisitorName());
        dto.setVisitorEmail(entity.getVisitorEmail());
        dto.setSubject(entity.getSubject());
        dto.setMessage(entity.getMessage());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setIsRead(entity.getIsRead());

        return dto;
    }

    public static ContactInfo toEntity(ContactMessagesDTO dto) {

        if (dto == null) return null;

        ContactInfo entity = new ContactInfo();

        entity.setId(dto.getId());
        entity.setVisitorName(dto.getVisitorName());
        entity.setVisitorEmail(dto.getVisitorEmail());
        entity.setSubject(dto.getSubject());
        entity.setMessage(dto.getMessage());
        entity.setIsRead(false);

        return entity;
    }
}