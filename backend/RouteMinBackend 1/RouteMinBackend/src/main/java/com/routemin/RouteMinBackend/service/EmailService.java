package com.routemin.RouteMinBackend.service;

import java.io.ByteArrayInputStream;

import org.springframework.core.io.InputStreamSource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;
import jakarta.mail.util.ByteArrayDataSource;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmailService {
                                
    private final JavaMailSender mailSender;

    /**
     * Send Normal Email
     */
    public void sendEmail(String to, String subject, String body) {

        try {
            System.out.println("======================================");
            System.out.println("Sending email...");
            System.out.println("To: " + to);
            System.out.println("Subject: " + subject);

        SimpleMailMessage message = new SimpleMailMessage();

            // Sender email (must match spring.mail.username)
            message.setFrom("vanaparthiadithi@gmail.com");

            // Recipient
            message.setTo(to);

            // Subject
            message.setSubject(subject);

            // Email Body
            message.setText(body);

            // Send Email
            mailSender.send(message);

            System.out.println("Email sent successfully!");
            System.out.println("======================================");

        } catch (Exception e) {

            System.out.println("======================================");
            System.out.println("Failed to send email!");
            e.printStackTrace();
            System.out.println("======================================");
        }
    }

    /**
     * Send OTP Email
     */
    public void sendOtpEmail(String email, String otp) {

        String subject = "RouteMin Password Reset OTP";

        String body = "Hello,\n\n"
                + "Your OTP for password reset is: " + otp + "\n\n"
                + "This OTP is valid for 5 minutes.\n\n"
                + "If you did not request this password reset, please ignore this email.\n\n"
                + "Regards,\n"
                + "RouteMin Team";

        sendEmail(email, subject, body);
    }

    public void sendSubscriptionPurchaseEmail(
            String to,
            String userName,
            java.math.BigDecimal amount,
            java.time.LocalDate startDate,
            java.time.LocalDate endDate,
            Long paymentId,
            byte[] invoicePdf) {

        try {

            MimeMessage message =
                    mailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(message, true);

            helper.setFrom("vanaparthiadithi@gmail.com");
            helper.setTo(to);

            helper.setSubject(
                    "RouteMin Premium Subscription & Invoice - RM-INV-" + paymentId
            );

            String body =
                    "Dear " + userName + ",\n\n"

                    + "Thank you for choosing RouteMin Premium.\n\n"

                    + "We’re pleased to confirm that your subscription "
                    + "has been successfully activated. Your payment of ₹"
                    + amount
                    + " was received successfully, and your Premium access "
                    + "is now active.\n\n"

                    + "Your subscription is valid from "
                    + startDate
                    + " through "
                    + endDate
                    + ".\n\n"

                    + "Payment ID: " + paymentId + "\n"
                    + "Invoice Number: RM-INV-" + paymentId + "\n\n"

                    + "Please find your payment invoice attached to this email.\n\n"

                    + "We appreciate your trust in RouteMin.\n\n"

                    + "Kind regards,\n"
                    + "RouteMin Team";

            helper.setText(body);

            ByteArrayDataSource dataSource =
                    new ByteArrayDataSource(
                            invoicePdf,
                            "application/pdf"
                    );

            helper.addAttachment(
                    "RouteMin-Invoice-" + paymentId + ".pdf",
                    dataSource
            );

            mailSender.send(message);

            System.out.println(
                    "Payment confirmation + invoice email sent successfully!"
            );


        } catch (Exception e) {

            System.err.println("========== EMAIL FAILED ==========");
            System.err.println("Email: " + to);
            System.err.println("Payment ID: " + paymentId);
            e.printStackTrace();
            System.err.println("==================================");

            // Do NOT throw exception
        }
    }


    public void sendTopUpPurchaseEmail(
            String to,
            String userName,
            java.math.BigDecimal amount,
            int creditsAdded,
            Long paymentId,
            byte[] invoicePdf) {

        try {

            MimeMessage message =
                    mailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(message, true);

            helper.setFrom("vanaparthiadithi@gmail.com");
            helper.setTo(to);

            helper.setSubject(
                    "RouteMin Top-Up Purchase & Invoice - RM-INV-" + paymentId
            );

            String body =
                    "Dear " + userName + ",\n\n"

                    + "Thank you for choosing RouteMin.\n\n"

                    + "Your Top-Up purchase has been successfully completed. "
                    + "Your payment of ₹"
                    + amount
                    + " was received successfully.\n\n"

                    + creditsAdded
                    + " additional credits have been added to your "
                    + "RouteMin account.\n\n"

                    + "Payment ID: " + paymentId + "\n"
                    + "Invoice Number: RM-INV-" + paymentId + "\n\n"

                    + "Please find your payment invoice attached to this email.\n\n"

                    + "Kind regards,\n"
                    + "RouteMin Team";

            helper.setText(body);

            ByteArrayDataSource dataSource =
                    new ByteArrayDataSource(
                            invoicePdf,
                            "application/pdf"
                    );

            helper.addAttachment(
                    "RouteMin-Invoice-" + paymentId + ".pdf",
                    dataSource
            );

            mailSender.send(message);

            System.out.println(
                    "Top-up confirmation + invoice email sent successfully!"
            );

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to send top-up confirmation email",
                    e
            );
        }
    }}

    