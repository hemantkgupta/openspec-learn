package com.example.demo;

import org.springframework.stereotype.Service;
import java.util.concurrent.ConcurrentHashMap;
import java.util.UUID;

@Service
public class UrlService {
    private final ConcurrentHashMap<String, String> urlStore = new ConcurrentHashMap<>();

    public String shorten(String longUrl) {
        String shortUrl = UUID.randomUUID().toString().substring(0, 7);
        urlStore.put(shortUrl, longUrl);
        return shortUrl;
    }

    public String getUrl(String shortUrl) {
        return urlStore.get(shortUrl);
    }
}
