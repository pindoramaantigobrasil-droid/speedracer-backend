package com.speedracer_backend.config;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class StorageConfig {

    @Value("${upload.dir}")
    private String uploadDir;

    @PostConstruct
    public void criarDiretorioUploads() throws IOException {

        Path path = Paths.get(uploadDir);

        if (Files.notExists(path)) {
            Files.createDirectories(path);
            System.out.println("Diretório de uploads criado: " + path.toAbsolutePath());
        }

    }

}