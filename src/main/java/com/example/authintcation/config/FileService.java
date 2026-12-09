package com.example.authintcation.config;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


@Service
public class FileService {

    private final FileUploadConfig fileConfig;

    public FileService(FileUploadConfig fileConfig) {
        this.fileConfig = fileConfig;
    }

    public String uploadSliderImage(MultipartFile file) throws IOException {

        if (file == null || file.isEmpty()) {
            throw new RuntimeException("Slider image is required");
        }

        String uploadDir = fileConfig.getSliderUploadPath();

        Files.createDirectories(Paths.get(uploadDir));

        String originalName = Paths.get(file.getOriginalFilename())
                .getFileName().toString();

        String extension = originalName.contains(".")
                ? originalName.substring(originalName.lastIndexOf("."))
                : "";

        String fileName = UUID.randomUUID() + extension;

        Path path = Paths.get(uploadDir).resolve(fileName);

        Files.copy(file.getInputStream(), path);

        return fileName;
    }
}