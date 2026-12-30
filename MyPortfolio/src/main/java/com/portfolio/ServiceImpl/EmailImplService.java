
package com.portfolio.ServiceImpl;

import com.portfolio.entity.ContactInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailImplService {

    private static final Logger logger = LoggerFactory.getLogger(EmailImplService.class);

    private final JavaMailSender mailSender;

    @Value("${portfolio.notification.email}")
    private String receiverEmail;

    @Value("${spring.mail.username}")
    private String senderEmail;

    public EmailImplService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendContactNotification(ContactInfo contact) {

        SimpleMailMessage mail = new SimpleMailMessage();

        mail.setFrom(senderEmail);
        mail.setTo(receiverEmail);

        mail.setSubject(
                "New Portfolio Contact: " + contact.getSubject());

        mail.setText(
                "You have received a new message from your portfolio.\n\n" +
                        "Name: " + contact.getVisitorName() + "\n" +
                        "Email: " + contact.getVisitorEmail() + "\n" +
                        "Subject: " + contact.getSubject() + "\n\n" +
                        "Message:\n" + contact.getMessage());

        mail.setReplyTo(contact.getVisitorEmail());

        mailSender.send(mail);

        logger.info("Contact notification email sent successfully to {}",
                receiverEmail);
    }
}
