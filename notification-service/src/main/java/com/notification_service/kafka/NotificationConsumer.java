package com.notification_service.kafka;

import com.notification_service.dto.OrderEvent;
import com.notification_service.service.EmailService;
import com.notification_service.service.SmsService;
import com.notification_service.service.WhatsappService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {

    private final EmailService emailService;
    private final SmsService smsService;
    private final WhatsappService whatsappService;

    public NotificationConsumer(
            EmailService emailService,
            SmsService smsService,
            WhatsappService whatsappService
    ) {
        this.emailService = emailService;
        this.smsService = smsService;
        this.whatsappService = whatsappService;
    }

    @KafkaListener(
            topics = "order-events",
            groupId = "notification-group"
    )
    public void consume(OrderEvent event) {

        System.out.println("Event Received : " + event.getEmail());

        if ("success".equalsIgnoreCase(event.getStatus())) {

            emailService.sendEmail(
                    event.getEmail(),
                    "Complete",
                    "Transaction Successful"
            );

            smsService.sendSms(
                    event.getMobile(),
                    "Transaction Completed"
            );

            whatsappService.sendWhatsappMessage(
                    event.getMobile(),
                    "Transaction Completed"
            );

        } else {

            emailService.sendEmail(
                    event.getEmail(),
                    "Incomplete",
                    "Transaction Failed"
            );

            smsService.sendSms(
                    event.getMobile(),
                    "Transaction Failed"
            );

            whatsappService.sendWhatsappMessage(
                    event.getMobile(),
                    "Transaction Failed"
            );
        }

        String subject = "Order Status Update";

        String body =
                "Order ID : " + event.getOrderId() +
                        "\nStatus : " + event.getStatus();

        System.out.println(subject);
        System.out.println(body);
    }
}