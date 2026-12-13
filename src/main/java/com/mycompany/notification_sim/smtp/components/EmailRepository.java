package com.mycompany.notification_sim.smtp.components;

import com.mycompany.notification_sim.smtp.beans.Email;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class EmailRepository {
    private final List<Email> emails = new CopyOnWriteArrayList<>();
    private final int maxRecentMessages;
    private long receivedSinceLastSummary;

    public EmailRepository(@Value("${notification.retention.max-recent-messages:1000}") int maxRecentMessages) {
        if (maxRecentMessages < 1) {
            throw new IllegalArgumentException("notification.retention.max-recent-messages must be at least 1");
        }
        this.maxRecentMessages = maxRecentMessages;
    }

    // Add newest at the top
    public synchronized void addEmail(Email email) {
        emails.addFirst(email);
        receivedSinceLastSummary++;
        trimOldestEmails();
    }

    public synchronized List<Email> getAllEmails() {
        return Collections.unmodifiableList(new CopyOnWriteArrayList<>(emails));
    }

    public synchronized void clear() {
        emails.clear();
    }

    public synchronized long drainReceivedEmailCount() {
        long receivedCount = receivedSinceLastSummary;
        receivedSinceLastSummary = 0;
        return receivedCount;
    }

    private void trimOldestEmails() {
        while (emails.size() > maxRecentMessages) {
            emails.removeLast();
        }
    }

    public synchronized long getCurrentEmailCount() {
        return emails.size();
    }

    public synchronized long getPendingEmailCount() {
        return receivedSinceLastSummary;
    }

    public synchronized Email getEmail(int index) {
        if (index < 0 || index >= emails.size()) return null;
        return emails.get(index);
    }
}
