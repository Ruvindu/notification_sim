package com.mycompany.notification_sim.sms_gw.components;

import com.mycompany.notification_sim.sms_gw.beans.SMS;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class SmsRepository {
    private final List<SMS> sms = new CopyOnWriteArrayList<>();

    // Add newest at the top
    public void addSms(SMS email) {
        sms.addFirst(email);
    }

    public List<SMS> getAllSms() {
        return Collections.unmodifiableList(new CopyOnWriteArrayList<>(sms));
    }

    public void clear() {
        sms.clear();
    }

    public SMS getSms(int index) {
        if (index < 0 || index >= sms.size()) return null;
        return sms.get(index);
    }
}
