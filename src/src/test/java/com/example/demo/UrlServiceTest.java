package com.example.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UrlServiceTest {

    @Test
    public void testShortenAndRetrieve() {
        UrlService urlService = new UrlService();
        String originalUrl = "https://example.com/very/long/path";
        
        // Test shortUrl generation
        String shortUrl = urlService.shorten(originalUrl);
        assertNotNull(shortUrl);
        assertEquals(7, shortUrl.length(), "Alias should be exactly 7 characters");

        // Test retrieval
        String retrievedUrl = urlService.getUrl(shortUrl);
        assertEquals(originalUrl, retrievedUrl, "Retrieved URL should match the original");
    }

    @Test
    public void testRetrieveNonExistent() {
        UrlService urlService = new UrlService();
        assertNull(urlService.getUrl("invalid"));
    }
}
