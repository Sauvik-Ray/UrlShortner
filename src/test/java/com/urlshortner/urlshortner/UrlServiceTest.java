package com.urlshortner.urlshortner;

import com.urlshortner.urlshortner.dto.UrlRequest;
import com.urlshortner.urlshortner.dto.UrlResponse;
import com.urlshortner.urlshortner.exception.CustomException;
import com.urlshortner.urlshortner.model.UrlMapping;
import com.urlshortner.urlshortner.repository.UrlMappingRepository;
import com.urlshortner.urlshortner.service.UrlService;
import com.urlshortner.urlshortner.service.strategy.IdGeneratorStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import java.time.LocalDateTime;
import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

public class UrlServiceTest {

    private UrlMappingRepository repository;
    private IdGeneratorStrategy idGenerator;
    private UrlService service;

    @BeforeEach
    void setup(){
        repository = mock(UrlMappingRepository.class);
        idGenerator = mock(IdGeneratorStrategy.class);

        service = new UrlService(repository, idGenerator);
        service.baseUrl = "http://localhost:8080/";
    }

    @Test
    void testCreateShortUrl_Success() {
        UrlRequest request = new UrlRequest("https://google.com");

        when(idGenerator.generateId()).thenReturn("abc123");
        when(repository.existsByShortId("abc123")).thenReturn(false);

        UrlResponse response =  service.createShortUrl(request);

        assertThat(response.getShortUrl()).isEqualTo("http://localhost:8080/abc123");

        ArgumentCaptor<UrlMapping> captor =  ArgumentCaptor.forClass(UrlMapping.class);
        verify(repository).save(captor.capture());

        assertThat(captor.getValue().getShortId()).isEqualTo("abc123");
    }

    @Test
    void testGetLongUrlAndIncrement_Success(){
        UrlMapping mapping = UrlMapping.builder()
                .id(1L)
                .shortId("abc123")
                .longUrl("https://google.com")
                .createdAt(LocalDateTime.now())
                .clicks(5L)
                .build();

        when(repository.findByShortId("abc123")).thenReturn(Optional.of(mapping));

        String result = service.getLongUrlAndIncrement("abc123");

        assertThat(result).isEqualTo("https://google.com");
        assertThat(mapping.getClicks()).isEqualTo(6L);

        verify(repository).save(mapping);
    }

    @Test
    void testGetStats_Success() {

        UrlMapping mapping = UrlMapping.builder()
                .shortId("abc123")
                .longUrl("https://google.com")
                .createdAt(LocalDateTime.now())
                .clicks(10L)
                .build();

        when(repository.findByShortId("abc123"))
                .thenReturn(Optional.of(mapping));

        UrlResponse response = service.getStats("abc123");

        assertThat(response.getLongUrl()).isEqualTo("https://google.com");
        assertThat(response.getClicks()).isEqualTo(10L);
        assertThat(response.getShortUrl()).isEqualTo("http://localhost:8080/abc123");
    }

    @Test
    void testGetStats_UrlNotFound() {
        when(repository.findByShortId("abc123"))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getStats("abc123"))
                .isInstanceOf(CustomException.class)
                .hasMessageContaining("does not exist");
    }
}
