package com.womensafety.womensafety_backend.controller;

import com.womensafety.womensafety_backend.model.Contact;
import com.womensafety.womensafety_backend.repo.ContactRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contacts")
@CrossOrigin(origins = "*")
public class ContactController {

    private final ContactRepository repo;

    public ContactController(ContactRepository repo) {
        this.repo = repo;
    }

    // Fetch all contacts of a user
    @GetMapping("/{userId}")
    public List<Contact> getContacts(@PathVariable long userId) {
        return repo.findByUserId(userId);
    }

    // Add contact for user
    @PostMapping("/{userId}")
    public Contact addContact(@PathVariable long userId, @RequestBody Contact c) {
        c.setUserId(userId);
        return repo.save(c);
    }
}
