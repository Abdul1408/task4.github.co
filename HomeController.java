package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // Home page
    @GetMapping("/")
    public String home() {

        return "index";
    }

    // Contacts dashboard
    @GetMapping("/view-contacts")
    public String contactsPage() {

        return "viewcontacts";
    }
}