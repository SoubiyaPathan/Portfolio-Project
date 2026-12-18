package com.portfolio.service;

import com.portfolio.dto.ContactMessagesDTO;
import com.portfolio.entity.ContactInfo;

import java.util.List;
import java.util.Optional;

public interface ContactMessageService {

    List<ContactMessagesDTO> getAllContacts();

    Optional<ContactMessagesDTO> getContactsById(Long id);

    ContactMessagesDTO saveContacts(ContactMessagesDTO contactInfoDto);

    ContactMessagesDTO updateContacts(Long id, ContactMessagesDTO updateContactDto);

    void deleteContacts(Long id);
}
