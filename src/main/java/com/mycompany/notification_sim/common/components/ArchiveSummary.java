package com.mycompany.notification_sim.common.components;

import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class ArchiveSummary {
    private long archivedEmailCount;
    private long archivedSmsCount;
    private Instant lastArchiveTime;

    public synchronized void addArchivedEmailCount(long count) {
        archivedEmailCount += count;
    }

    public synchronized void addArchivedSmsCount(long count) {
        archivedSmsCount += count;
    }

    public synchronized void markArchiveCompleted() {
        lastArchiveTime = Instant.now();
    }

    public synchronized long getArchivedEmailCount() {
        return archivedEmailCount;
    }

    public synchronized long getArchivedSmsCount() {
        return archivedSmsCount;
    }

    public synchronized long getTotalEmailCount(long currentCount) {
        return archivedEmailCount + currentCount;
    }

    public synchronized long getTotalSmsCount(long currentCount) {
        return archivedSmsCount + currentCount;
    }

    public synchronized Instant getLastArchiveTime() {
        return lastArchiveTime;
    }
}
