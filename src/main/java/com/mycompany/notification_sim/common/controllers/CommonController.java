package com.mycompany.notification_sim.common.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CommonController {
    @GetMapping("/sim")
    public String simulators() {
        return "sim";
    }

}
