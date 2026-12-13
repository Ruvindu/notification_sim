package com.mycompany.notification_sim.common.components;

import com.mycompany.notification_sim.sms_gw.components.SmsRepository;
import com.mycompany.notification_sim.smtp.components.EmailRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(prefix = "notification.archive", name = "enabled", havingValue = "true")
public class NotificationArchiveScheduler {
    private final EmailRepository emailRepository;
    private final SmsRepository smsRepository;
    private final ArchiveSummary archiveSummary;

    public NotificationArchiveScheduler(EmailRepository emailRepository,
                                        SmsRepository smsRepository,
                                        ArchiveSummary archiveSummary) {
        this.emailRepository = emailRepository;
        this.smsRepository = smsRepository;
        this.archiveSummary = archiveSummary;
    }

    @Scheduled(fixedRateString = "${notification.archive.interval-ms:60000}")
    public synchronized void archiveReceivedNotifications() {
        long receivedEmails = emailRepository.drainReceivedEmailCount();
        long receivedSms = smsRepository.drainReceivedSmsCount();
        archiveSummary.addArchivedEmailCount(receivedEmails);
        archiveSummary.addArchivedSmsCount(receivedSms);
        archiveSummary.markArchiveCompleted();
    }
}
