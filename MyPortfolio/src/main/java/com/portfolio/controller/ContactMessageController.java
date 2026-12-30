package com.portfolio.controller;

import com.portfolio.ServiceImpl.EmailImplService;
import com.portfolio.dto.ContactMessagesDTO;
import com.portfolio.entity.ContactInfo;
import com.portfolio.service.ContactMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contactInfo")
@CrossOrigin(originPatterns = { "http://localhost:4200", "https://*.vercel.app", "https://*.onrender.com" })
public class ContactMessageController {

    @Autowired
    private ContactMessageService contactMessageService;

    @Autowired
    private EmailImplService emailImplService;

    // @PostMapping
    // public ResponseEntity<?> saveContact(@RequestBody ContactMessagesDTO contact)
    // {

    // // Save contact information in database
    // ContactMessagesDTO savedContact =
    // contactMessageService.saveContacts(contact);

    // // Send email notification
    // try {
    // ContactInfo contactInfo = new ContactInfo();

    // contactInfo.setVisitorName(savedContact.getVisitorName());
    // contactInfo.setVisitorEmail(savedContact.getVisitorEmail());
    // contactInfo.setSubject(savedContact.getSubject());
    // contactInfo.setMessage(savedContact.getMessage());

    // emailImplService.sendContactNotification(contactInfo);

    // } catch (Exception e) {
    // System.err.println(
    // "Email sending failed: " + e.getMessage());
    // }

    // return ResponseEntity.ok(
    // "Your message has been submitted successfully!");
    // }

    @PostMapping
    public ResponseEntity<?> saveContact(
            @RequestBody ContactMessagesDTO contact) {

        // Save contact information in database
        ContactMessagesDTO savedContact = contactMessageService.saveContacts(contact);

        // Email temporarily disabled for testing
        System.out.println(
                "Contact saved successfully. Email disabled.");

        return ResponseEntity.ok(
                "Your message has been submitted successfully!");
    }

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

    // @PostMapping
    // public ResponseEntity<ContactMessagesDTO> saveCertificates(@RequestBody
    // ContactMessagesDTO contactInfoDto) {

    // return ResponseEntity.ok(contactMessageService.saveContacts(contactInfoDto));
    // }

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
