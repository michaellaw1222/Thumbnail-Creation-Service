package com.example.homework.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.example.homework.service.ThumbnailService;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/thumbnails")
public class ThumbnailController {

    @Autowired
    private ThumbnailService thumbnailService;

    @PostMapping("/upload")
    public ResponseEntity<?> uploadAndResize(
            @RequestParam("images") List<MultipartFile> files,
            @RequestParam(name = "width", required = false) String  width,
            @RequestParam(name = "height", required = false) String  height,
            @RequestParam(name = "preset", required = false) String preset) {
        try {
            int widthValue = validatePositiveInteger(width, "Width");
            int heightValue = validatePositiveInteger(height, "Height");

            var thumbnails = thumbnailService.createThumbnails(files, widthValue, heightValue, preset);
            return ResponseEntity.status(HttpStatus.CREATED).body(thumbnails);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }

    private int validatePositiveInteger(String value, String paramName) {
        try {
            int intValue = Integer.parseInt(value);
            if (intValue <= 0) {
                throw new NumberFormatException(paramName + " must be a positive integer.");
            }
            return intValue;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(paramName + " must be a positive integer.");
        }
    }

    @GetMapping("/retrieve/{filename}")
    public ResponseEntity<?> getThumbnail(@PathVariable String filename) {
        try {
            byte[] thumbnail = thumbnailService.getThumbnail(filename);
            return ResponseEntity.ok(thumbnail);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Thumbnail not found");
        }
    }
}