package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.http.MediaType;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;

@WebMvcTest(UrlController.class)
@Import(UrlService.class)
public class UrlControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UrlService urlService;

    @Test
    public void testShortenUrl_Scenario1() throws Exception {
        String jsonPayload = "{\"url\": \"https://example.com/very/long/path\"}";
        
        mockMvc.perform(post("/api/v1/shorten")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonPayload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.shortUrl").exists());
    }

    @Test
    public void testRedirectUrl_Scenario1() throws Exception {
        // First shorten a URL directly in the service to establish state
        String originalUrl = "https://example.com/test/redirect";
        String shortUrlId = urlService.shorten(originalUrl);

        mockMvc.perform(get("/" + shortUrlId))
                .andExpect(status().isFound())
                .andExpect(header().string("Location", originalUrl));
    }

    @Test
    public void testRedirectUrl_Scenario2_NotFound() throws Exception {
        mockMvc.perform(get("/thisdoesnotexist"))
                .andExpect(status().isNotFound());
    }
}
