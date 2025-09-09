package com.proyectPr.generadorFactura.controller;

import com.itextpdf.kernel.pdf.DocumentInfoHelper;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.proyectPr.generadorFactura.model.FacturaData;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/api/factura")
//@CrossOrigin(origins = "http://localhost:4321")
public class FacturaController {

    // creamos un flujo de salida en memoria
    @PostMapping("/generarPdF")
    public ResponseEntity<byte[]> generarFacturaPdF(@RequestBody FacturaData facturaData) throws UnsupportedEncodingException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter escribirPdf = new PdfWriter(baos);
        PdfDocument pdf = new PdfDocument(escribirPdf);
        Document document = new Document(pdf);


        // agregamos contenido al documento pdf
        document.add(new Paragraph("Factura PDF"));
        document.add(new Paragraph("Numero de Factura: "+ facturaData.getCode()));
        document.add(new Paragraph("Nombre Cliente: "+ facturaData.getName()));
        document.add(new Paragraph("Apellido Cliente: "+ facturaData.getLast_name()));
        document.add(new Paragraph("Fecha de Factura: "+ facturaData.getFecha()));
        document.add(new Paragraph("Direccion: "+ facturaData.getDireccion()));
        document.add(new Paragraph("Telefono: "+facturaData.getTelfono()));
        document.add(new Paragraph("Email: "+facturaData.getEmail()));
        document.add(new Paragraph("total: "+facturaData.getTotal()));

        // finalizamos la escritura
        document.close();

        byte[] pdfBytes = baos.toByteArray();
        String nombreF =  facturaData.getName()+ facturaData.getLast_name();
        String nombreFactura = "Factura_"+nombreF+"_"+facturaData.getFecha()+".pdf";
        String encodeFileName = URLEncoder.encode(nombreFactura, StandardCharsets.UTF_8.toString().replace("\\+", "%20"));


        // Configurar los encabezados de la respuesta HTTP
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename="+encodeFileName);
//        headers.setContentDispositionFormData("filename", nombreFactura);

        // Enviar la respuesta con el PDF en el cuerpo
        return ResponseEntity.ok().headers(headers).body(pdfBytes);

    }
}
