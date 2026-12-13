package com.mycompany.notification_sim.smtp.components;

import com.mycompany.notification_sim.smtp.beans.Email;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class EmailRepository {
    private final List<Email> emails = new CopyOnWriteArrayList<>();
    // Add newest at the top
    public synchronized void addEmail(Email email) {
        emails.addFirst(email);
    }

    public synchronized List<Email> getAllEmails() {
        return Collections.unmodifiableList(new CopyOnWriteArrayList<>(emails));
    }

    public synchronized void clear() {
        emails.clear();
    }

    public synchronized long archiveReceivedEmails() {
        long archivedCount = emails.size();
        emails.clear();
        return archivedCount;
    }

    public synchronized long getCurrentEmailCount() {
        return emails.size();
    }

    public synchronized Email getEmail(int index) {
        if (index < 0 || index >= emails.size()) return null;
        return emails.get(index);
    }
}
