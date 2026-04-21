package com.example.TransportManagementSystemNurmukhamed.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Value("${app.name}")
    private String appName;

    public void sendVerificationCode(String toEmail, String verificationCode, String firstName) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);
            message.setSubject("Код подтверждения регистрации - " + appName);

            String emailBody = "Здравствуйте, " + firstName + "!\n\n" +
                    "Спасибо за регистрацию в системе " + appName + ".\n\n" +
                    "Ваш код подтверждения: " + verificationCode + "\n\n" +
                    "Этот код действителен в течение 15 минут.\n\n" +
                    "Если вы не регистрировались, проигнорируйте это письмо.\n\n" +
                    "С уважением,\n" +
                    "Команда " + appName;

            message.setText(emailBody);
            mailSender.send(message);
            System.out.println("Письмо с кодом верификации отправлено на: " + toEmail);
        } catch (Exception e) {
            System.err.println("Ошибка при отправке письма: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void sendWelcomeEmail(String toEmail, String firstName, String lastName) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);
            message.setSubject("Добро пожаловать в " + appName);

            String emailBody = "Здравствуйте, " + firstName + " " + lastName + "!\n\n" +
                    "Ваш аккаунт успешно верифицирован.\n\n" +
                    "Теперь вы можете полноценно пользоваться всеми возможностями " + appName + ".\n\n" +
                    "С уважением,\n" +
                    "Команда " + appName;

            message.setText(emailBody);
            mailSender.send(message);
        } catch (Exception e) {
            System.err.println("Ошибка при отправке приветственного письма: " + e.getMessage());
        }
    }

    public void sendPasswordResetEmail(String toEmail, String resetCode, String firstName) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);
            message.setSubject("Восстановление пароля - " + appName);

            String emailBody = "Здравствуйте, " + firstName + "!\n\n" +
                    "Мы получили запрос на восстановление пароля.\n\n" +
                    "Код для восстановления: " + resetCode + "\n\n" +
                    "Этот код действителен в течение 30 минут.\n\n" +
                    "С уважением,\n" +
                    "Команда " + appName;

            message.setText(emailBody);
            mailSender.send(message);
        } catch (Exception e) {
            System.err.println("Ошибка при отправке письма восстановления: " + e.getMessage());
        }
    }
}

