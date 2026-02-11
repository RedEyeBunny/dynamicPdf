package com.example.dynamicPdf.controller;


import com.example.dynamicPdf.dtos.invoiceDto;
import com.example.dynamicPdf.services.pdfService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.MediaType;


@Controller
@Slf4j
@RequestMapping("generate")
public class createPdfController {

    private final pdfService pdfService;
    public createPdfController(pdfService pdfService) {
        this.pdfService = pdfService;
    }

    @PostMapping(value = "pdf", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<byte[]> generate(@RequestBody invoiceDto invoice) {

        byte[] pdfBytes = pdfService.generatePdf(invoice);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "invoice.pdf");
        headers.setContentLength(pdfBytes.length);

        return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);


    }
}


