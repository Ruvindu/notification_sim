package com.mycompany.notification_sim.smtp.components;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "smtp.simulator")
@Data
public class SmtpServerConfig {
    private int port = 2525;
    private String host = "localhost";
    private boolean enabled = true;
}

