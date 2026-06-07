package com.hms.user.userms.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired(required = false)
    private JavaMailSender mailSender;

    public void sendSimpleEmail(String to, String subject, String content) {
        try {
            if (mailSender == null) {
                System.out.println("--- MOCK EMAIL LOG START ---");
                System.out.println("To: " + to);
                System.out.println("Subject: " + subject);
                System.out.println("Body: " + content);
                System.out.println("--- MOCK EMAIL LOG END ---");
                return;
            }
            
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject(subject);
            message.setText(content);
            mailSender.send(message);
        } catch (Exception e) {
            System.err.println("FAILED TO SEND ACTUAL EMAIL. Fallback logging to console...");
            System.out.println("--- MOCK EMAIL LOG START ---");
            System.out.println("To: " + to);
            System.out.println("Subject: " + subject);
            System.out.println("Body: " + content);
            System.out.println("--- MOCK EMAIL LOG END ---");
        }
    }
}
