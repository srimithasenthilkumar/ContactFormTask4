package com.maincrafts.contactmanagement.controller;

import com.maincrafts.contactmanagement.entity.Contact;
import com.maincrafts.contactmanagement.repository.ContactRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Validated
public class ContactController {
    private final ContactRepository contactRepository;

    public ContactController(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @PostMapping("/submit")
    public ResponseEntity<Contact> submitContact(@Valid @RequestBody ContactRequest request) {
        Contact contact = new Contact(
                request.getName().trim(),
                request.getEmail().trim(),
                request.getMessage().trim()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(contactRepository.save(contact));
    }

    @GetMapping("/contacts")
    public List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }

    public static class ContactRequest {
        @NotBlank private String name;
        @NotBlank @Email private String email;
        @NotBlank private String message;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }
}
