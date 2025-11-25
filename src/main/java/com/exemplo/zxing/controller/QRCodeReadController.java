package com.exemplo.zxing.controller;

import com.exemplo.zxing.services.QRCodeReaderService;
import com.google.zxing.NotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/qr")
public class QRCodeReadController {

    private final QRCodeReaderService readerService;

    public QRCodeReadController(QRCodeReaderService readerService) {
        this.readerService = readerService;
    }

    @PostMapping("/ler")
    public ResponseEntity<?> ler(@RequestParam("arquivo") MultipartFile arquivo)
            throws IOException, NotFoundException {

        String texto = readerService.lerQRCode(arquivo.getInputStream());

        return ResponseEntity.ok("Conteúdo do QR: " + texto);
    }
}
