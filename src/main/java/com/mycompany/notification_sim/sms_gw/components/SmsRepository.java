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
    public synchronized void addSms(SMS email) {
        sms.addFirst(email);
    }

    public synchronized List<SMS> getAllSms() {
        return Collections.unmodifiableList(new CopyOnWriteArrayList<>(sms));
    }

    public synchronized void clear() {
        sms.clear();
    }

    public synchronized long archiveReceivedSms() {
        long archivedCount = sms.size();
        sms.clear();
        return archivedCount;
    }

    public synchronized long getCurrentSmsCount() {
        return sms.size();
    }

    public synchronized SMS getSms(int index) {
        if (index < 0 || index >= sms.size()) return null;
        return sms.get(index);
    }
}
