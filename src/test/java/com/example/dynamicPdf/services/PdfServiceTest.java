package com.example.dynamicPdf.services;

import com.example.dynamicPdf.dtos.invoiceDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class PdfServiceTest {

    @Autowired
    private pdfService pdfService;

    @Test
    void shouldGeneratePdfSuccessfully() {

        invoiceDto invoice = new invoiceDto();
        invoice.setSeller("Test Seller");
        invoice.setBuyer("Test Buyer");

        byte[] pdfBytes = pdfService.generatePdf(invoice);

        assertNotNull(pdfBytes);
        assertTrue(pdfBytes.length > 0);
        assertEquals("%PDF", new String(pdfBytes, 0, 4));
    }
}
