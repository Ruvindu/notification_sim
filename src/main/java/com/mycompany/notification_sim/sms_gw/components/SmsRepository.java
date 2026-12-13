package com.mycompany.notification_sim.sms_gw.components;

import com.mycompany.notification_sim.sms_gw.beans.SMS;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class SmsRepository {
    private final List<SMS> sms = new CopyOnWriteArrayList<>();
    private final int maxRecentMessages;
    private long receivedSinceLastSummary;

    public SmsRepository(@Value("${notification.retention.max-recent-messages:1000}") int maxRecentMessages) {
        if (maxRecentMessages < 1) {
            throw new IllegalArgumentException("notification.retention.max-recent-messages must be at least 1");
        }
        this.maxRecentMessages = maxRecentMessages;
    }

    // Add newest at the top
    public synchronized void addSms(SMS email) {
        sms.addFirst(email);
        receivedSinceLastSummary++;
        trimOldestSms();
    }

    public synchronized List<SMS> getAllSms() {
        return Collections.unmodifiableList(new CopyOnWriteArrayList<>(sms));
    }

    public synchronized void clear() {
        sms.clear();
    }

    public synchronized long drainReceivedSmsCount() {
        long receivedCount = receivedSinceLastSummary;
        receivedSinceLastSummary = 0;
        return receivedCount;
    }

    private void trimOldestSms() {
        while (sms.size() > maxRecentMessages) {
            sms.removeLast();
        }
    }

    public synchronized long getCurrentSmsCount() {
        return sms.size();
    }

    public synchronized long getPendingSmsCount() {
        return receivedSinceLastSummary;
    }

    public synchronized SMS getSms(int index) {
        if (index < 0 || index >= sms.size()) return null;
        return sms.get(index);
    }
}
