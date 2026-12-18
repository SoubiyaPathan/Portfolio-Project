package com.portfolio.ServiceImpl;

import com.portfolio.dto.ContactMessagesDTO;
import com.portfolio.entity.ContactInfo;
import com.portfolio.mapper.ContactMessagesMapper;
import com.portfolio.repository.ContactMessageRepository;
import com.portfolio.service.ContactMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ContactMessageImplService implements ContactMessageService {

    @Autowired
    private ContactMessageRepository contactMessageRepository;

    @Override
    public List<ContactMessagesDTO> getAllContacts() {

        return contactMessageRepository.findAll()
                .stream()
                .map(ContactMessagesMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<ContactMessagesDTO> getContactsById(Long id) {

        return contactMessageRepository.findById(id)
                .map(ContactMessagesMapper::toDTO);
    }

    @Override
    public ContactMessagesDTO saveContacts(ContactMessagesDTO contactInfoDto ) {

        ContactInfo contactInfo = ContactMessagesMapper.toEntity(contactInfoDto);

        ContactInfo saved = contactMessageRepository.save(contactInfo);

        return ContactMessagesMapper.toDTO(saved);
    }

    @Override
    public ContactMessagesDTO updateContacts(Long id, ContactMessagesDTO updateContactInfoDto) {

        ContactInfo existingMessage = contactMessageRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Contact message not found"));

        existingMessage.setVisitorName(updateContactInfoDto.getVisitorName());
        existingMessage.setVisitorEmail(updateContactInfoDto.getVisitorEmail());
        existingMessage.setSubject(updateContactInfoDto.getSubject());
        existingMessage.setMessage(updateContactInfoDto.getMessage());

        existingMessage.setIsRead(updateContactInfoDto.getIsRead());

        ContactInfo updatedContact = contactMessageRepository.save(existingMessage);

        return ContactMessagesMapper.toDTO(updatedContact);
    }

    @Override
    public void deleteContacts(Long id) {
        if(!contactMessageRepository.existsById(id)){
            throw new RuntimeException("ContactInfo not found");
        }
        contactMessageRepository.deleteById(id);
    }
}
