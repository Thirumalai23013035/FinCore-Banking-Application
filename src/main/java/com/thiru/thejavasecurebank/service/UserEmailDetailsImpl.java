package com.thiru.thejavasecurebank.service;

import com.thiru.thejavasecurebank.dto.EmailDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class UserEmailDetailsImpl implements UserEmailDetails {

    @Autowired
    private JavaMailSender javaMailSender;

    @Value("${spring.mail.username}")
    private String mailSender;

    @Override
    public void sending_email(EmailDetails emailDetails) {
        try
        {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(mailSender);
            message.setText(emailDetails.getMessageBody());
            message.setSubject(emailDetails.getSubject());
            message.setTo(emailDetails.getRecipient());

            javaMailSender.send(message);
            System.out.println("Mail successfully sended");
        } catch (MailException e) {
            System.out.println("invalid");
        }

    }
}
