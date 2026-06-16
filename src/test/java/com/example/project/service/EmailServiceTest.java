package com.example.project.service;

.example.project.service;

import com.example.project.model.Log;
import jakarta.mail.MessagingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessage;
import org.springframework.mail.javamail.MimeMessageHelper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmailServiceTest {

    @Mock
    private JavaMailSender mailSender;

    @Mock
    private MimeMessage message;

    @Mock
    private MimeMessageHelper helper;

    @InjectMocks
    private EmailService emailService;

    @BeforeEach
    void setup() {
        when(mailSender.createMimeMessage()).thenReturn(message);
        when(message.createMimeMessageHelper(any(), any())).thenReturn(helper);
    }

    @Test
    void sendHtmlEmail_NoBcc_NoException() throws MessagingException {
        // Arrange
        String[] to = {"to@example.com"};
        String[] cc = {"cc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act
        emailService.sendHtmlEmail(to, cc, null, subject, htmlContent);

        // Assert
        verify(mailSender).send(message);
        verify(helper).setFrom(any());
        verify(helper).setTo(to);
        verify(helper).setCc(cc);
        verify(helper).setSubject(subject);
        verify(helper).setText(htmlContent, true);
    }

    @Test
    void sendHtmlEmail_NullTo_NoException() throws MessagingException {
        // Arrange
        String[] to = null;
        String[] cc = {"cc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act
        emailService.sendHtmlEmail(to, cc, null, subject, htmlContent);

        // Assert
        verify(mailSender).send(message);
        verify(helper).setFrom(any());
        verify(helper).setCc(cc);
        verify(helper).setSubject(subject);
        verify(helper).setText(htmlContent, true);
    }

    @Test
    void sendHtmlEmail_NullCc_NoException() throws MessagingException {
        // Arrange
        String[] to = {"to@example.com"};
        String[] cc = null;
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act
        emailService.sendHtmlEmail(to, cc, null, subject, htmlContent);

        // Assert
        verify(mailSender).send(message);
        verify(helper).setFrom(any());
        verify(helper).setTo(to);
        verify(helper).setSubject(subject);
        verify(helper).setText(htmlContent, true);
    }

    @Test
    void sendHtmlEmail_NullBcc_NoException() throws MessagingException {
        // Arrange
        String[] to = {"to@example.com"};
        String[] cc = {"cc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act
        emailService.sendHtmlEmail(to, cc, null, subject, htmlContent);

        // Assert
        verify(mailSender).send(message);
        verify(helper).setFrom(any());
        verify(helper).setTo(to);
        verify(helper).setCc(cc);
        verify(helper).setSubject(subject);
        verify(helper).setText(htmlContent, true);
    }

    @Test
    void sendHtmlEmail_EmptyBcc_NoException() throws MessagingException {
        // Arrange
        String[] to = {"to@example.com"};
        String[] cc = {"cc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";
        String[] bcc = {};

        // Act
        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);

        // Assert
        verify(mailSender).send(message);
        verify(helper).setFrom(any());
        verify(helper).setTo(to);
        verify(helper).setCc(cc);
        verify(helper).setBcc(bcc);
        verify(helper).setSubject(subject);
        verify(helper).setText(htmlContent, true);
    }

    @Test
    void sendHtmlEmail_NullMailFrom_NoException() throws MessagingException {
        // Arrange
        String[] to = {"to@example.com"};
        String[] cc = {"cc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        when(mailFrom).thenReturn(null);

        // Act
        emailService.sendHtmlEmail(to, cc, null, subject, htmlContent);

        // Assert
        verify(mailSender).send(message);
        verify(helper).setTo(to);
        verify(helper).setCc(cc);
        verify(helper).setSubject(subject);
        verify(helper).setText(htmlContent, true);
    }

    @Test
    void sendHtmlEmail_BlankMailFrom_NoException() throws MessagingException {
        // Arrange
        String[] to = {"to@example.com"};
        String[] cc = {"cc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        when(mailFrom).thenReturn("");

        // Act
        emailService.sendHtmlEmail(to, cc, null, subject, htmlContent);

        // Assert
        verify(mailSender).send(message);
        verify(helper).setTo(to);
        verify(helper).setCc(cc);
        verify(helper).setSubject(subject);
        verify(helper).setText(htmlContent, true);
    }

    @Test
    void sendHtmlEmail_NullHtmlContent_ThrowsMessagingException() {
        // Arrange
        String[] to = {"to@example.com"};
        String[] cc = {"cc@example.com"};
        String subject = "Test Subject";
        String htmlContent = null;

        // Act and Assert
        assertThatThrownBy(() -> emailService.sendHtmlEmail(to, cc, null, subject, htmlContent))
                .isInstanceOf(MessagingException.class);
    }
}