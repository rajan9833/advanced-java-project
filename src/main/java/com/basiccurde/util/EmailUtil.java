package com.basiccurde.util;

import java.util.Properties;
import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

public class EmailUtil {
private static  final String SENDER_EMAIL= "rrajan70054@gmail.com";
private static final String APP_PASSWORD ="evud xsoa vzwm ksyo";


 public static void sendmail(String toEmail,String studentName,String course) {
	String host = "smtp."+"gmail.com";
	
	
	Properties props =new Properties();
	
	props.put("mail.smtp.auth","true");
	props.put("mail.smtp.starttls.enable", "true");
	props.put("mail.smtp.host", host);
	props.put("mail.smtp.port", "587");
	
	Session session = Session.getInstance(props, new Authenticator() {
		
		@Override
        protected PasswordAuthentication getPasswordAuthentication() {
            return new PasswordAuthentication(SENDER_EMAIL, APP_PASSWORD);
        }
    });
	
	try {
        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(SENDER_EMAIL));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
        message.setSubject("Registration Successful - Student Portal");
        
        // ye texet jayega user ko
        message.setText("Hello " + studentName + ",\n\n"
                + "Your registration is successful for the course: " + course + ".\n\n"
                + "Regards,\nAdmin");

        Transport.send(message);
        System.out.println("Mail sent to: " + toEmail);

    } catch (MessagingException e) {
        e.printStackTrace();
    }
}
}