package com.example.demo;

import org.springframework.stereotype.Service;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class UrlService {
    private final ConcurrentHashMap<String, String> urlStore = new ConcurrentHashMap<>();
    private final SnowflakeIdGenerator idGenerator;

    public UrlService() {
        // Arbitrary workerId=1 for MVP
        this.idGenerator = new SnowflakeIdGenerator(1L);
    }

    public String shorten(String longUrl) {
        long numericId = idGenerator.nextId();
        String shortUrl = Base62Encoder.encode(numericId);
        urlStore.put(shortUrl, longUrl);
        return shortUrl;
    }

    public String getUrl(String shortUrl) {
        return urlStore.get(shortUrl);
    }
}
