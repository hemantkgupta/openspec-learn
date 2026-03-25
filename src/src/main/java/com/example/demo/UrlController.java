package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Value;

import java.net.URI;

@RestController
public class UrlController {

    private final UrlService urlService;
    
    @Value("${app.domain:http://localhost:8080}")
    private String domain;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    @PostMapping("/api/v1/shorten")
    public ResponseEntity<UrlDto> shortenUrl(@RequestBody UrlDto request) {
        if (request.getUrl() == null || request.getUrl().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        String shortUrlId = urlService.shorten(request.getUrl());
        String fullShortUrl = domain + "/" + shortUrlId;
        
        return ResponseEntity.ok(new UrlDto(null, fullShortUrl));
    }

    @GetMapping("/{shortUrl}")
    public ResponseEntity<Void> redirectUrl(@PathVariable String shortUrl) {
        String longUrl = urlService.getUrl(shortUrl);
        if (longUrl == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(longUrl))
                .build();
    }
}
