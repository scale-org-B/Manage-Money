package com.karth.moneyManager.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmailService {

	
	private final JavaMailSender mailsender;
	@Value("${spring.mail.properties.mail.smtp.from}")
	private  String fromEmail;
	
	public void sendEmail(String toEmail,String sub,String text) {
		SimpleMailMessage msg=new SimpleMailMessage();
		msg.setTo(toEmail);
		msg.setFrom(fromEmail);
	    msg.setSubject(sub);
	    msg.setText(text);
	    mailsender.send(msg);
	}
}
