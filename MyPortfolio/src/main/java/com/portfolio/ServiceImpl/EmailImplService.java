package com.portfolio.ServiceImpl;

import com.portfolio.entity.ContactInfo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailImplService {

    private final JavaMailSender mailSender;

    @Value("${portfolio.notification.email}")
    private String receiverEmail;

    public EmailImplService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendContactNotification(ContactInfo contact) {

        SimpleMailMessage mail = new SimpleMailMessage();

        mail.setTo(receiverEmail);

        mail.setSubject(
                "New Portfolio Contact: " + contact.getSubject()
        );

        mail.setText(
                "You have received a new message from your portfolio.\n\n" +
                        "Name: " + contact.getVisitorName() + "\n" +
                        "Email: " + contact.getVisitorEmail() + "\n" +
                        "Subject: " + contact.getSubject() + "\n\n" +
                        "Message:\n" + contact.getMessage()
        );
        mail.setReplyTo(contact.getVisitorEmail());
        mailSender.send(mail);
    }
}