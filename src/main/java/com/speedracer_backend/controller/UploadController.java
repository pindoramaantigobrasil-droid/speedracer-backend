package com.speedracer_backend.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/upload")
@Tag(name = "Upload de Imagens")
public class UploadController {

    @Value("${upload.dir:uploads}")
    private String uploadDir;

    @PostMapping("/imagem")
    @Operation(summary = "Upload de imagem")
    public ResponseEntity<Map<String, String>> uploadImagem(
            @RequestParam("arquivo") MultipartFile arquivo
    ) throws IOException {

        if (arquivo.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        Path pasta = Paths.get(uploadDir);

        if (!Files.exists(pasta)) {
            Files.createDirectories(pasta);
        }

        String extensao = StringUtils.getFilenameExtension(
                arquivo.getOriginalFilename()
        );

        String nomeArquivo = UUID.randomUUID().toString();

        if (extensao != null && !extensao.isBlank()) {
            nomeArquivo += "." + extensao;
        }

        Path destino = pasta.resolve(nomeArquivo);

        Files.copy(
                arquivo.getInputStream(),
                destino,
                StandardCopyOption.REPLACE_EXISTING
        );

        Map<String, String> resposta = new HashMap<>();

        resposta.put("nomeArquivo", nomeArquivo);
        resposta.put("url", "/uploads/" + nomeArquivo);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(resposta);
    }

}