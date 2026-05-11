package com.notification_service.controller;



import com.notification_service.dto.WhatsappRequest;
import com.notification_service.service.WhatsappService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/whatsapp")
public class WhatsappController {

    @Autowired
    private WhatsappService whatsappService;

    @PostMapping("/send")
    public String sendWhatsapp(@RequestBody WhatsappRequest request) {

        return whatsappService.sendWhatsappMessage(
                request.getTo(),
                request.getMessage()
        );
    }
}
