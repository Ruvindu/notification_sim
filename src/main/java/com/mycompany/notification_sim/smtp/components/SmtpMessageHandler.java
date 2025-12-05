package com.mycompany.notification_sim.smtp.components;

import com.mycompany.notification_sim.smtp.utils.Handler;
import org.springframework.stereotype.Component;
import org.subethamail.smtp.MessageContext;
import org.subethamail.smtp.MessageHandler;
import org.subethamail.smtp.MessageHandlerFactory;
import org.subethamail.smtp.helper.SimpleMessageListener;

import java.io.InputStream;

@Component
public class SmtpMessageHandler implements SimpleMessageListener, MessageHandlerFactory {

    private final EmailRepository emailRepository;

    public SmtpMessageHandler(EmailRepository emailRepository) {
        this.emailRepository = emailRepository;
    }


    @Override
    public MessageHandler create(MessageContext ctx) {
        return new Handler(emailRepository, ctx);
    }

    @Override
    public boolean accept(String s, String s1) {
        return false;
    }

    // Implement SimpleMessageListener for compatibility
    @Override
    public void deliver(String from, String recipient, InputStream data) {
        // Not used when using MessageHandlerFactory
    }
}
