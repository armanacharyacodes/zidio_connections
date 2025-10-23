package com.zidio_connections.zidio_connections.service;

import com.zidio_connections.zidio_connections.dto.EmailingRequestDTO;
import jakarta.mail.internet.MimeMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.Map;

@Service
@Slf4j
public class EmailingService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendEmail(EmailingRequestDTO request) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

            helper.setTo(request.getTo().toArray(new String[0]));

            if (request.getCc() != null && !request.getCc().isEmpty()) {
                helper.setCc(request.getCc().toArray(new String[0]));
            }

            if (request.getBcc() != null && !request.getBcc().isEmpty()) {
                helper.setBcc(request.getBcc().toArray(new String[0]));
            }

            helper.setSubject(request.getSubject());
            helper.setText(request.getBody(), request.isHtml());

            if (request.getAttachmentPaths() != null) {
                for (String path : request.getAttachmentPaths()) {
                    File file = new File(path);
                    if (file.exists()) {
                        helper.addAttachment(file.getName(), new FileSystemResource(file));
                    } else {
                        log.warn("Attachment not found at path: {}", path);
                    }
                }
            }

            if (request.getInlineImages() != null) {
                for (Map.Entry<String, String> entry : request.getInlineImages().entrySet()) {
                    File file = new File(entry.getValue());
                    if (file.exists()) {
                        helper.addInline(entry.getKey(), new FileSystemResource(file));
                    } else {
                        log.warn("Inline image not found for contentId: {}, path: {}", entry.getKey(), entry.getValue());
                    }
                }
            }

            mailSender.send(mimeMessage);
            log.info("Email successfully sent to {}", request.getTo());

        } catch (Exception e) {
            log.error("Failed to send email to {}. Reason: {}", request.getTo(), e.getMessage(), e);
            throw new RuntimeException("Email sending failed", e);
        }
    }

    public void sendInvoiceViaEmail(EmailingRequestDTO req, File pdfFile) {
        try {
            // add the invoice to the existing DTO
            req.getAttachmentPaths().add(pdfFile.getAbsolutePath());

            // send exactly like a normal email
            sendEmail(req);

            log.info("Invoice {} mailed to {}", pdfFile.getName(), req.getTo());

        } catch (Exception e) {
            log.error("Could not mail invoice {}", pdfFile.getName(), e);
            throw new RuntimeException("Invoice email failed", e);
        }
    }

}
