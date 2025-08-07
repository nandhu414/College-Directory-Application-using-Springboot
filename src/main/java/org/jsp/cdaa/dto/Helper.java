package org.jsp.cdaa.dto;

import org.jsp.cdaa.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class Helper {
	
	@Autowired
	private JavaMailSender javamailsender;
	
	public static int getOtp() {
		double otp=Math.random()*10000;
		while(otp<1000) {
			otp=Math.random()*10000;
		}
		return (int)otp;
	}

	
	
	public void sendAccountCreationEmail(User user) {
		MimeMessage mimeMessage=javamailsender.createMimeMessage();
		
		MimeMessageHelper helper=new MimeMessageHelper(mimeMessage);
		try {
			helper.setTo(user.getEmail());
			helper.setSubject("Account Created");
			
			String htmlText="<html>\r\n"
					+ "  <head>\r\n"
					+ "    <style>\r\n"
					+ "      body {\r\n"
					+ "        font-family: Arial, sans-serif;\r\n"
					+ "        background-color: #f4f4f4;\r\n"
					+ "        padding: 20px;\r\n"
					+ "      }\r\n"
					+ "      .email-container {\r\n"
					+ "        max-width: 500px;\r\n"
					+ "        margin: auto;\r\n"
					+ "        background: #ffffff;\r\n"
					+ "        padding: 20px;\r\n"
					+ "        border-radius: 10px;\r\n"
					+ "        box-shadow: 0px 0px 10px rgba(0, 0, 0, 0.1);\r\n"
					+ "      }\r\n"
					+ "      .header {\r\n"
					+ "        font-size: 22px;\r\n"
					+ "        font-weight: bold;\r\n"
					+ "        color: #333;\r\n"
					+ "        text-align: center;\r\n"
					+ "      }\r\n"
					+ "      .content {\r\n"
					+ "        font-size: 16px;\r\n"
					+ "        color: #555;\r\n"
					+ "        line-height: 1.6;\r\n"
					+ "      }\r\n"
					+ "      .otp {\r\n"
					+ "        font-size: 24px;\r\n"
					+ "        font-weight: bold;\r\n"
					+ "        color: #e63946;\r\n"
					+ "        text-align: center;\r\n"
					+ "        margin: 20px auto;\r\n"
					+ "        padding: 10px;\r\n"
					+ "        border: 2px dashed #e63946;\r\n"
					+ "        display: inline-block;\r\n"
					+ "      }\r\n"
					+ "      .button {\r\n"
					+ "        display: block;\r\n"
					+ "        width: 200px;\r\n"
					+ "        background: #007bff;\r\n"
					+ "        color: #ffffff;\r\n"
					+ "        text-align: center;\r\n"
					+ "        padding: 12px;\r\n"
					+ "        border-radius: 5px;\r\n"
					+ "        text-decoration: none;\r\n"
					+ "        font-size: 16px;\r\n"
					+ "        margin: 20px auto;\r\n"
					+ "      }\r\n"
					+ "      .button:hover {\r\n"
					+ "        background: #0056b3;\r\n"
					+ "      }\r\n"
					+ "      .footer {\r\n"
					+ "        margin-top: 20px;\r\n"
					+ "        font-size: 14px;\r\n"
					+ "        text-align: center;\r\n"
					+ "        color: #888;\r\n"
					+ "      }\r\n"
					+ "      .footer a {\r\n"
					+ "        color: #007bff;\r\n"
					+ "        text-decoration: none;\r\n"
					+ "      }\r\n"
					+ "      .footer a:hover {\r\n"
					+ "        text-decoration: underline;\r\n"
					+ "      }\r\n"
					+ "    </style>\r\n"
					+ "  </head>\r\n"
					+ "  <body>\r\n"
					+ "    <div class=\"email-container\">\r\n"
					+ "      <p class=\"header\"> Welcome to Our Service, <b>"+user.getName()+"</b>!</p>\r\n"
					+ "      <p class=\"content\">\r\n"
					+ "        Your account has been successfully created. To complete your\r\n"
					+ "        verification, please use the OTP below.\r\n"
					+ "      </p>\r\n"
					+ "      <p class=\"otp\">"+user.getOtp()+"</p>\r\n"
					+ "      <p class=\"content>\r\n"
					+ "        This OTP is valid for <b>10 minutes</b>. Do not share it with anyone for security reasons.\r\n"
					+ "      </p>\r\n"
					+ "      <a href=\"https://yourwebsite.com/verify\" class=\"button\">Verify Your Account</a>\r\n"
					+ "    </div>\r\n"
					+ "  </body>\r\n"
					+ "</html>\r\n"
					+ "";
			
			helper.setText(htmlText, true);
			javamailsender.send(mimeMessage);
			
			
		} catch (MessagingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
