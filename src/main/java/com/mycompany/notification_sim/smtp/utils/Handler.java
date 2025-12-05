package com.mycompany.notification_sim.smtp.utils;

import com.mycompany.notification_sim.smtp.components.Email;
import com.mycompany.notification_sim.smtp.components.EmailRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.subethamail.smtp.MessageContext;
import org.subethamail.smtp.MessageHandler;
import org.subethamail.smtp.RejectException;

import javax.mail.Session;
import javax.mail.internet.MimeMessage;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Handler implements MessageHandler {
    private static final Logger logger = LogManager.getLogger(Handler.class);
    private final EmailRepository emailRepository;

    MessageContext ctx;
    String from;
    List<String> recipients = new ArrayList<>();

    public Handler(EmailRepository emailRepository, MessageContext ctx) {
        this.emailRepository = emailRepository;
        this.ctx = ctx;
    }

    @Override
    public void from(String from) throws RejectException {
        this.from = from;
    }

    @Override
    public void recipient(String recipient) throws RejectException {
        this.recipients.add(recipient);
    }

    @Override
    public void data(InputStream data) throws IOException {
        try {
            MimeMessage mimeMessage = new MimeMessage(Session.getDefaultInstance(System.getProperties()), data);

            String subject = mimeMessage.getSubject();
            String body = getTextFromMimeMessage(mimeMessage);

            // Extract CC/BCC if available (SubEthaSMTP doesn't give them directly)
            List<String> cc = List.of();
            List<String> bcc = List.of();

            Email email = new Email(from, recipients, cc, bcc, subject, body, LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
            emailRepository.addEmail(email);

            logger.info("-----------------------------------------------------------------------");
            logger.info("Received email from: {}", from);
            logger.info("To: {}", recipients);
            logger.info("Subject:  {}", subject);
        } catch (Exception e) {
            throw new IOException("Failed to parse email", e);
        }
    }

    @Override
    public void done() {
        // Cleanup if needed
    }

    // Simple text extraction (handles text/plain and text/html)
    private String getTextFromMimeMessage(MimeMessage message) throws Exception {
        if (message.isMimeType("text/plain")) {
            return (String) message.getContent();
        } else if (message.isMimeType("text/html")) {
            return (String) message.getContent(); // You can use Jsoup to strip HTML if needed
        } else if (message.getContent() instanceof String) {
            return (String) message.getContent();
        }
        return "[Binary or complex content - not displayed]";
    }
}
