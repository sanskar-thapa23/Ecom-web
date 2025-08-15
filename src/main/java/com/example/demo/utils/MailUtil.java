package com.example.demo.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;
@Component
public class MailUtil {
	@Autowired
	private JavaMailSender mailsend;
	
	public void senddmail(String toEmail,String subject,String message) {
		SimpleMailMessage mail=new SimpleMailMessage();
		mail.setTo(toEmail);
		mail.setSubject(subject);
		mail.setText(message);
		mailsend.send(mail);
		
	}

}
