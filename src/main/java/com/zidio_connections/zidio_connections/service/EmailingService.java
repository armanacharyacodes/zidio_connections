package com.zidio_connections.zidio_connections.service;

import com.zidio_connections.zidio_connections.dto.EmailingRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailingService {

    @Autowired
    private JavaMailSender mailSender;

    public String sendEmail(EmailingRequestDTO request) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(request.getTo());
            message.setSubject(request.getSubject());
            message.setText(request.getBody());
            mailSender.send(message);
            return "Email sent successful";
        } catch (Exception e) {
            return "Failed to email";
        }
    }
}
