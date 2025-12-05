package com.mycompany.notification_sim.smtp.controllers;

import com.mycompany.notification_sim.smtp.components.Email;
import com.mycompany.notification_sim.smtp.components.EmailRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class EmailController {
    private final EmailRepository emailRepository;

    public EmailController(EmailRepository emailRepository) {
        this.emailRepository = emailRepository;
    }

    @GetMapping("/emails")
    public String listEmails(Model model) {
        model.addAttribute("emails", emailRepository.getAllEmails());
        return "emails";
    }

    @GetMapping("/emails/{index}")
    public String viewEmail(@PathVariable int index, Model model) {
        Email email = emailRepository.getEmail(index);
        if (email == null) {
            return "redirect:/emails";
        }
        model.addAttribute("email", email);
        model.addAttribute("index", index);
        model.addAttribute("allEmails", emailRepository.getAllEmails());
        return "email-detail";
    }

    @GetMapping("/emails/clear")
    public String clearEmails() {
        emailRepository.clear();
        return "redirect:/emails";
    }
}
