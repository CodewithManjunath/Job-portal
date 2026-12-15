package com.jobportal.service;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

/**
 * Service interface for storing, deleting, and loading uploaded resume PDFs.
 * Demonstrates Method Overloading: store(file) and store(file, folderName).
 */
public interface FileStorageService {
    String store(MultipartFile file);
    String store(MultipartFile file, String folderName);
    void delete(String storedPath);
    Resource loadAsResource(String storedPath);
}
