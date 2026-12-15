package com.jobportal.service;

import com.jobportal.exception.InvalidInputException;
import com.jobportal.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.*;
import java.util.UUID;

/**
 * Stores PDF resumes safely outside static resources using random UUID filenames.
 */
@Service
public class FileStorageServiceImpl implements FileStorageService {

    private final Path rootUploadLocation;

    public FileStorageServiceImpl(@Value("${app.upload.dir:uploads}") String uploadDir) {
        this.rootUploadLocation = Paths.get(uploadDir).toAbsolutePath().normalize();
        try {
            Files.createDirectories(this.rootUploadLocation);
        } catch (IOException e) {
            throw new RuntimeException("Could not initialize upload directory", e);
        }
    }

    @Override
    public String store(MultipartFile file) {
        return store(file, "resumes");
    }

    @Override
    public String store(MultipartFile file, String folderName) {
        if (file == null || file.isEmpty()) {
            throw new InvalidInputException("Please select a PDF file to upload");
        }
        if (file.getSize() > 2 * 1024 * 1024) {
            throw new InvalidInputException("Resume size must not exceed 2 MB");
        }

        String originalFilename = file.getOriginalFilename();
        String contentType = file.getContentType();

        boolean validExtension = originalFilename != null && originalFilename.toLowerCase().endsWith(".pdf");
        boolean validMime = "application/pdf".equalsIgnoreCase(contentType);

        if (!validExtension || !validMime) {
            throw new InvalidInputException("Only valid PDF files (.pdf) are allowed");
        }

        try {
            Path targetFolder = this.rootUploadLocation.resolve(folderName).normalize();
            Files.createDirectories(targetFolder);

            String randomFileName = UUID.randomUUID() + ".pdf";
            Path destinationFile = targetFolder.resolve(randomFileName).normalize();

            if (!destinationFile.startsWith(targetFolder)) {
                throw new InvalidInputException("Invalid file path");
            }

            Files.copy(file.getInputStream(), destinationFile, StandardCopyOption.REPLACE_EXISTING);
            return folderName + "/" + randomFileName;
        } catch (IOException e) {
            throw new RuntimeException("Failed to store resume file", e);
        }
    }

    @Override
    public void delete(String storedPath) {
        if (storedPath == null || storedPath.isBlank()) {
            return;
        }
        try {
            Path filePath = this.rootUploadLocation.resolve(storedPath).normalize();
            if (filePath.startsWith(this.rootUploadLocation)) {
                Files.deleteIfExists(filePath);
            }
        } catch (IOException ignored) {
        }
    }

    @Override
    public Resource loadAsResource(String storedPath) {
        if (storedPath == null || storedPath.isBlank()) {
            throw new ResourceNotFoundException("No resume uploaded for this candidate");
        }
        try {
            Path filePath = this.rootUploadLocation.resolve(storedPath).normalize();
            Resource resource = new UrlResource(filePath.toUri());
            if (resource.exists() && resource.isReadable()) {
                return resource;
            }
            throw new ResourceNotFoundException("Resume file not found on server");
        } catch (MalformedURLException e) {
            throw new ResourceNotFoundException("Invalid resume file path");
        }
    }
}
