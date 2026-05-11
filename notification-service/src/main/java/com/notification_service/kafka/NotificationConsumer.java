package com.notification_service.kafka;

import com.notification_service.dto.OrderEvent;
import com.notification_service.service.EmailService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {

    private EmailService emailService;

    public NotificationConsumer(EmailService emailService) {
        this.emailService = emailService;
    }

    @KafkaListener(
            topics = "order-events",
            groupId = "notification-group"
    )
    public void consume(OrderEvent event) {

        System.out.println("Event Received : " + event.getEmail());

        if(event.getStatus().equals("success")){
            emailService.sendEmail(event.getEmail(),"Complete","success");
        }else {
            emailService.sendEmail(event.getEmail(),"InComplete","mFailed");
        }


        String subject = "Order Status Update";

        String body =
                "Order ID : " + event.getOrderId() +
                        "\\nStatus : " + event.getStatus();

        System.out.println(subject);
        System.out.println(body);
    }
}