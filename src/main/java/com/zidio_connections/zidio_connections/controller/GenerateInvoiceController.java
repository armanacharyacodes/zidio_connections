package com.zidio_connections.zidio_connections.controller;

import com.zidio_connections.zidio_connections.dto.EmailingRequestDTO;
import com.zidio_connections.zidio_connections.entity.Payment;
import com.zidio_connections.zidio_connections.repository.PaymentRepository;
import com.zidio_connections.zidio_connections.service.EmailingService;
import com.zidio_connections.zidio_connections.service.GenerateInvoiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/invoice")
@RequiredArgsConstructor
public class GenerateInvoiceController {

    private final GenerateInvoiceService invoiceService;
    private final PaymentRepository paymentRepository;
    private final EmailingService emailingService;

    @GetMapping("/{txId}/generateInvoice")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN','ROLE_RECRUITER','ROLE_APPLIER')")
    public ResponseEntity<byte[]> generateInvoice(@PathVariable String txId) {
        Payment payment = paymentRepository.findByTransactionId(txId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Payment not found"));

        byte[] pdfBytes = invoiceService.generateInvoice(payment);

        String tx = payment.getTransactionId();
        File invoice = new File(System.getProperty("java.io.tmpdir"), "invoice_" + tx + ".pdf");
        try {
            Files.write(invoice.toPath(), pdfBytes);
        } catch (IOException e) {
            throw new RuntimeException("Could not save invoice", e);
        }

        String myEmail = "armanacharya11@gmail.com";
        EmailingRequestDTO mail = EmailingRequestDTO.builder()
                .to(List.of(myEmail))   // or recruiter email – whichever you store
                .subject("Your payment invoice")
                .body("Please find your invoice attached.")
                .html(false)
                .attachmentPaths(new ArrayList<>(List.of(invoice.getAbsolutePath())))
                .build();
        emailingService.sendInvoiceViaEmail(mail, invoice);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDisposition(
                ContentDisposition.inline()
                        .filename("invoice_" + tx + ".pdf")
                        .build());
        headers.setContentLength(pdfBytes.length);

        return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
    }
}