package com.example.contactform;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/contact")
public class ContactController {

    @PostMapping
    public String handleForm(
            @RequestParam("name") String name,
            @RequestParam("email") String email,
            @RequestParam("message") String message
    ) {
        // Log the incoming form data
        System.out.println("=== Contact Form Submission ===");
        System.out.println("Name    : " + name);
        System.out.println("Email   : " + email);
        System.out.println("Message : " + message);
        System.out.println("===============================");

        // In a real app, you might save this to a database or send an email
        return "Thank you, " + name + "! Your message has been received.";
    }
}