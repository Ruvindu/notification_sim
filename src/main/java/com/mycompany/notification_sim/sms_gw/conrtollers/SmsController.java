package com.mycompany.notification_sim.sms_gw.conrtollers;

import com.mycompany.notification_sim.sms_gw.components.SmsRepository;
import com.mycompany.notification_sim.common.components.ArchiveSummary;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SmsController {
    private final SmsRepository smsRepository;
    private final ArchiveSummary archiveSummary;

    @Value("${sms.gw.receive.dummy.phone}")
    private String dummyPhone;

    public SmsController(SmsRepository smsRepository, ArchiveSummary archiveSummary) {
        this.smsRepository = smsRepository;
        this.archiveSummary = archiveSummary;
    }

    @GetMapping("/sms")
    public String listSms(Model model) {
        var messages = smsRepository.getAllSms();
        model.addAttribute("sms", messages);
        model.addAttribute("currentSmsCount", messages.size());
        model.addAttribute("totalSmsCount", archiveSummary.getTotalSmsCount(smsRepository.getPendingSmsCount()));
        model.addAttribute("lastArchiveTime", archiveSummary.getLastArchiveTime());
        model.addAttribute("dummyPhone", dummyPhone);
        return "sms";
    }

    @GetMapping("/sms/clear")
    public String clearSms() {
        smsRepository.clear();
        return "redirect:/sms";
    }
}
