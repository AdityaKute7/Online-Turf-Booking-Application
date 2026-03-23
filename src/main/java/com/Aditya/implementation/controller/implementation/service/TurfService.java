package com.Aditya.implementation.controller.implementation.service;

import com.Aditya.implementation.controller.implementation.model.Turf;
import com.Aditya.implementation.controller.implementation.repository.TurfRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TurfService {

    @Autowired
    private TurfRepository turfRepository;

    @Value("${file.upload-dir:uploads}")
    private String uploadDir;

    public Turf saveTurf(Turf turf, MultipartFile image) throws IOException {
        if (image != null && !image.isEmpty()) {
            // Create uploads directory if it doesn't exist
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            String fileName = UUID.randomUUID() + "_" + image.getOriginalFilename();
            Path filePath = uploadPath.resolve(fileName);
            Files.copy(image.getInputStream(), filePath);
            turf.setImagePath("/uploads/" + fileName);
        } else {
            // Default image based on sport
            turf.setImagePath(getDefaultImage(turf.getSport()));
        }
        return turfRepository.save(turf);
    }

    private String getDefaultImage(String sport) {
        if (sport == null) return "https://images.unsplash.com/photo-1531415074968-036ba1b575da?w=500&auto=format&fit=crop&q=60";
        return switch (sport.toUpperCase()) {
            case "CRICKET" -> "https://images.unsplash.com/photo-1624193634221-33b652971323?w=500&auto=format&fit=crop&q=60";
            case "BADMINTON" -> "https://images.unsplash.com/photo-1626224583764-f87db24ac4ea?w=500&auto=format&fit=crop&q=60";
            case "BOX_CRICKET" -> "https://images.unsplash.com/photo-1595210382266-2d0077c1f541?w=500&auto=format&fit=crop&q=60";
            default -> "https://images.unsplash.com/photo-1531415074968-036ba1b575da?w=500&auto=format&fit=crop&q=60";
        };
    }

    public List<Turf> getAllTurfs() {
        return turfRepository.findAll();
    }

    public List<Turf> getTurfsByOwner(String ownerUsername) {
        return turfRepository.findByOwnerUsername(ownerUsername);
    }

    public Optional<Turf> getTurfById(Long id) {
        return turfRepository.findById(id);
    }

    public void deleteTurf(Long id) {
        turfRepository.deleteById(id);
    }

    public List<Turf> getTurfsBySport(String sport) {
        return turfRepository.findBySport(sport);
    }
}
