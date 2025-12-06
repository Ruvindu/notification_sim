package com.mycompany.notification_sim.sms_gw.conrtollers;

import com.mycompany.notification_sim.sms_gw.components.SmsRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SmsController {
    private final SmsRepository smsRepository;

    @Value("${sms.gw.receive.dummy.phone}")
    private String dummyPhone;

    public SmsController(SmsRepository smsRepository) {
        this.smsRepository = smsRepository;
    }

    @GetMapping("/sms")
    public String listSms(Model model) {
        model.addAttribute("sms", smsRepository.getAllSms());
        model.addAttribute("dummyPhone", dummyPhone);
        return "sms";
    }

    @GetMapping("/sms/clear")
    public String clearSms() {
        smsRepository.clear();
        return "redirect:/sms";
    }
}
