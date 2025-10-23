package com.zidio_connections.zidio_connections.service;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import com.zidio_connections.zidio_connections.entity.Payment;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

@Slf4j
@Service
public class GenerateInvoiceService {

    public byte[] generateInvoice(Payment payment) {
        Document document = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            PdfWriter.getInstance(document, out);
            document.open();

            Font titleFont = new Font(Font.ITALIC, 18, Font.BOLD);
            Paragraph title = new Paragraph("Payment Invoice", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);

            document.add(Paragraph.getInstance(" ")); // blank line
            document.add(new Paragraph("Invoice ID: " + payment.getTransactionId()));
            document.add(new Paragraph("User ID: " + payment.getUserId()));
            document.add(new Paragraph("Subscription Plan: " + payment.getPlan()));
            document.add(new Paragraph("Currency: " + payment.getCurrency()));
            document.add(new Paragraph("Amount Paid: " + payment.getAmount()));
            document.add(new Paragraph("Payment Status: " + payment.getStatus()));
            document.add(new Paragraph("Payment Time: " + payment.getTimeStamp()));

            document.close();
            return out.toByteArray();

        } catch (Exception e) {
            log.error("PDF generation failed for tx {}", payment.getTransactionId(), e);
            throw new RuntimeException("Could not generate invoice", e);
        }
    }
}