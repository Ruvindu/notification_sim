package com.mycompany.notification_sim.smtp.controllers;

import com.mycompany.notification_sim.smtp.beans.Email;
import com.mycompany.notification_sim.smtp.components.EmailRepository;
import com.mycompany.notification_sim.common.components.ArchiveSummary;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class EmailController {
    private final EmailRepository emailRepository;
    private final ArchiveSummary archiveSummary;

    public EmailController(EmailRepository emailRepository, ArchiveSummary archiveSummary) {
        this.emailRepository = emailRepository;
        this.archiveSummary = archiveSummary;
    }

    @GetMapping("/emails")
    public String listEmails(Model model) {
        var emails = emailRepository.getAllEmails();
        model.addAttribute("emails", emails);
        model.addAttribute("currentEmailCount", emails.size());
        model.addAttribute("totalEmailCount", archiveSummary.getTotalEmailCount(emailRepository.getPendingEmailCount()));
        model.addAttribute("lastArchiveTime", archiveSummary.getLastArchiveTime());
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
