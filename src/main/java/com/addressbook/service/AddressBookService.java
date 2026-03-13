package com.addressbook.service;

import java.util.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;

import com.addressbook.model.Contact;
import com.addressbook.repository.ContactRepository;
@Service
public class AddressBookService {

    @Autowired
    private ContactRepository repository;
    //UC-2
    public Contact addContact(Contact contact) {
        return repository.save(contact);
    }
    
}

