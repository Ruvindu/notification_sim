package com.mycompany.notification_sim.sms_gw.beans;

public record SMS(
        String to,
        String body,
        String receivedDate
) {
}
