package com.mycompany.notification_sim.sms_gw.conrtollers;

import com.mycompany.notification_sim.sms_gw.beans.SMS;
import com.mycompany.notification_sim.sms_gw.beans.Status;
import com.mycompany.notification_sim.sms_gw.components.SmsRepository;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@RestController
@RequestMapping(path = "/simulator")
public class SmsGwController {
    private static final Logger logger = LogManager.getLogger(SmsGwController.class);
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final SmsRepository smsRepository;

    @Value("${sms.gw.receive.dummy.phone}")
    private String dummyPhone;

    public SmsGwController(SmsRepository smsRepository) {
        this.smsRepository = smsRepository;
    }

    @PostMapping("/send/sms")
    public ResponseEntity<Status> push(@RequestBody String msgObject) {
        try {
            // Convert request JSON to a Map (because receivedDate is not coming)
            Map<String, String> map = objectMapper.readValue(msgObject, Map.class);

            // Generate current system date/time
            String now = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            // Create new SMS object with system date
            SMS sms = new SMS(map.get("to"), map.get("body"), now);

            logger.info("Received SMS: {}", sms);

            //receive defined
            if (sms.to().equals(dummyPhone)) {
                smsRepository.addSms(sms);
                logger.info("Saved SMS: {}", sms);
            }
            //receive any
            if (dummyPhone == null) {
                smsRepository.addSms(sms);
                logger.info("Saved SMS: {}", sms);
            }

            Status status = new Status(1, "Success");
            return ResponseEntity.ok(status);

        } catch (Exception e) {
            logger.error("Unable to process sms request", e);

            Status status = new Status(-1, "Failed");
            return ResponseEntity.badRequest().body(status);
        }
    }

}
