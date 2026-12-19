package com.portfolio.controller;

import com.portfolio.dto.ContactMessagesDTO;
import com.portfolio.entity.ContactInfo;
import com.portfolio.service.ContactMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contactInfo")
@CrossOrigin(originPatterns = {"http://localhost:4200", "https://*.vercel.app", "https://*.onrender.com"})
public class ContactMessageController {

    @Autowired
    private ContactMessageService contactMessageService;

    @GetMapping
    public ResponseEntity<List<ContactMessagesDTO>> getAllContacts() {
        return ResponseEntity.ok(
                contactMessageService.getAllContacts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContactMessagesDTO> getContactsById(@PathVariable Long id) {

        return contactMessageService.getContactsById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ContactMessagesDTO> saveCertificates(@RequestBody ContactMessagesDTO contactInfoDto) {

        return ResponseEntity.ok(contactMessageService.saveContacts(contactInfoDto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContactMessagesDTO> updateContacts(
            @PathVariable Long id,
            @RequestBody ContactMessagesDTO contactMessagesDTO) {

        return ResponseEntity.ok(contactMessageService.updateContacts(id, contactMessagesDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContacts(@PathVariable Long id) {

        contactMessageService.deleteContacts(id);

        return ResponseEntity.noContent().build();
    }
}
