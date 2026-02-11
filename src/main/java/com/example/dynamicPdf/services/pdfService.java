package com.example.dynamicPdf.services;

import com.example.dynamicPdf.dtos.invoiceDto;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;

@Service
public class pdfService {
    @Autowired
    SpringTemplateEngine templateEngine;

    public byte[] generatePdf(invoiceDto invoiceRequest){
        try{
            Context context = new Context();
            context.setVariable("invoiceDto", invoiceRequest);

            String htmlContent = templateEngine.process("invoice", context);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            PdfRendererBuilder pdfRendererBuilder = new PdfRendererBuilder();

            pdfRendererBuilder.useFastMode();
            pdfRendererBuilder.withHtmlContent(htmlContent, null);
            pdfRendererBuilder.toStream(byteArrayOutputStream);
            pdfRendererBuilder.run();

            byte[] pdfBytes = byteArrayOutputStream.toByteArray();
            System.out.println("PDF SIZE: " + pdfBytes.length);
            System.out.println("PDF: " + Arrays.toString(pdfBytes));

            return byteArrayOutputStream.toByteArray();
        }catch(Exception e){
            throw new RuntimeException("Error while generating pdf: ", e);
        }
    }
}