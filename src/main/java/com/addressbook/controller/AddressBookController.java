package com.addressbook.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/addressbook")
public class AddressBookController {

    @GetMapping("/home")
    public String greet() {
        return "Welcome To Address Book";
    }
 }