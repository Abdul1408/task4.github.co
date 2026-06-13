package com.example.demo.controller;

import com.example.demo.model.Contact;
import com.example.demo.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for managing Contact submissions.
 */
@RestController
@RequestMapping("/api/contacts")
public class ContactController {

    private final ContactRepository repository;

    @Autowired
    public ContactController(ContactRepository repository) {
        this.repository = repository;
    }

    /**
     * Save a new contact.
     *
     * @param contact Contact object from request body
     * @return Success message
     */
    @PostMapping("/submit")
    public ResponseEntity<String> submitForm(@RequestBody Contact contact) {
        repository.save(contact);
        return ResponseEntity.ok("Contact saved successfully!");
    }

    /**
     * Retrieve all contacts.
     *
     * @return List of contacts
     */
    @GetMapping
    public ResponseEntity<List<Contact>> getAllContacts() {
        return ResponseEntity.ok(repository.findAll());
    }
}
