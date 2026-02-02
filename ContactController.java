package com.example.contactapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.contactapp.entity.Contact;
import com.example.contactapp.repository.ContactRepository;

import java.util.List;

@RestController
@CrossOrigin
public class ContactController {

    @Autowired
    private ContactRepository repository;

    @PostMapping("/save")
    public String save(@RequestBody Contact contact) {
        repository.save(contact);
        return "Saved!";
    }

    @GetMapping("/contacts")
    public List<Contact> all() {
        return repository.findAll();
    }
}
