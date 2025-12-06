package com.mycompany.notification_sim.smtp.beans;

import java.util.List;

public record Email(
        String from,
        List<String> to,
        List<String> cc,
        List<String> bcc,
        String subject,
        String body,
        String receivedDate
) {
}
