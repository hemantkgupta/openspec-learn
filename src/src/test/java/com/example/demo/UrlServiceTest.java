package com.example.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UrlServiceTest {

    @Test
    public void testShortenAndRetrieve() {
        UrlService urlService = new UrlService();
        String originalUrl = "https://example.com/very/long/path";
        
        String shortUrl = urlService.shorten(originalUrl);
        assertNotNull(shortUrl);
        assertTrue(shortUrl.length() <= 7, "Alias should be at most 7 characters in Base62 Snowflake");
        assertFalse(shortUrl.isBlank());

        String retrievedUrl = urlService.getUrl(shortUrl);
        assertEquals(originalUrl, retrievedUrl, "Retrieved URL should match the original");
    }

    @Test
    public void testRetrieveNonExistent() {
        UrlService urlService = new UrlService();
        assertNull(urlService.getUrl("invalid"));
    }
}
