package com.mycompany.notification_sim.smtp.components;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.subethamail.smtp.server.SMTPServer;

@Component
public class SmtpServerRunner implements CommandLineRunner {
    private static final Logger logger = LogManager.getLogger(SmtpServerRunner.class);

    private final SmtpServerConfig config;
    private final SmtpMessageHandler messageHandler;
    private SMTPServer smtpServer;

    @Value("${server.address}")
    private String address;
    @Value("${server.port}")
    private int port;

    public SmtpServerRunner(SmtpServerConfig config, SmtpMessageHandler messageHandler) {
        this.config = config;
        this.messageHandler = messageHandler;
    }

    @Override
    public void run(String... args) {
        if (!config.isEnabled()) {
            logger.warn("SMTP simulator is disabled");
            return;
        }

        smtpServer = new SMTPServer(messageHandler);
        smtpServer.setHostName(config.getHost());
        smtpServer.setPort(config.getPort());
        smtpServer.start();

        logger.info("SMTP Simulator started on port {}", config.getPort());
        logger.info("You can view received emails at: http://{}:{}/emails", address, port);
    }

    public void stop() {
        if (smtpServer != null && smtpServer.isRunning()) {
            smtpServer.stop();
            System.out.println("SMTP Simulator stopped.");
        }
    }
}
