package com.urlshortner.urlshortner;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.urlshortner.urlshortner.controller.UrlController;
import com.urlshortner.urlshortner.dto.UrlRequest;
import com.urlshortner.urlshortner.dto.UrlResponse;
import com.urlshortner.urlshortner.service.UrlService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.time.LocalDateTime;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UrlController.class)
public class UrlControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UrlService urlService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreateShortUrl() throws Exception {
        UrlRequest request = new UrlRequest();
        request.setLongUrl("https://google.com");

        UrlResponse response = UrlResponse.builder()
                .longUrl("https://google.com")
                .shortUrl("http://localhost:8080/abc123")
                .createdAt(LocalDateTime.now())
                .clicks(0L)
                .build();

        when(urlService.createShortUrl(request)).thenReturn(response);

        mockMvc.perform(post("/api/shorten")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.longUrl").value("https://google.com"))
                .andExpect(jsonPath("$.shortUrl").value("http://localhost:8080/abc123"))
                .andExpect(jsonPath("$.clicks").value(0));
    }

    @Test
    void testGetStats() throws Exception {
        UrlResponse response = UrlResponse.builder()
                .longUrl("https://google.com")
                .shortUrl("http://localhost:8080/abc123")
                .createdAt(LocalDateTime.now())
                .clicks(5L)
                .build();

        when(urlService.getStats("abc123")).thenReturn(response);

        mockMvc.perform(get("/api/stats/abc123"));
    }
}