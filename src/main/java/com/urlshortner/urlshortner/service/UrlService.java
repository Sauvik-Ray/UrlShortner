package com.urlshortner.urlshortner.service;

import com.urlshortner.urlshortner.dto.UrlRequest;
import com.urlshortner.urlshortner.dto.UrlResponse;
import com.urlshortner.urlshortner.exception.CustomException;
import com.urlshortner.urlshortner.exception.ErrorCode;
import com.urlshortner.urlshortner.model.UrlMapping;
import com.urlshortner.urlshortner.repository.UrlMappingRepository;
import com.urlshortner.urlshortner.service.strategy.IdGeneratorStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UrlService {

    private final UrlMappingRepository urlMappingRepository;
    private final IdGeneratorStrategy idGeneratorStrategy;

    @Value("${app.base-url}")
    public String baseUrl;

    public UrlResponse createShortUrl(UrlRequest request){

        if (request.getLongUrl() == null || request.getLongUrl().isBlank()) {
            throw new CustomException(
                    ErrorCode.INVALID_URL,
                    "Long URL must not be empty"
            );
        }

        String shortId;

        do {
            shortId = idGeneratorStrategy.generateId();
        }
        while (urlMappingRepository.existsByShortId(shortId));

        UrlMapping mapping = UrlMapping.builder()
                .shortId(shortId)
                .longUrl(request.getLongUrl())
                .createdAt(LocalDateTime.now())
                .clicks(0L)
                .build();

        urlMappingRepository.save(mapping);

        return UrlResponse.builder()
                .longUrl(mapping.getLongUrl())
                .shortUrl(baseUrl + shortId)
                .createdAt(mapping.getCreatedAt())
                .clicks(mapping.getClicks())
                .build();
    }

    public String getLongUrlAndIncrement(String shortId){

        UrlMapping mapping = urlMappingRepository.findByShortId(shortId)
                .orElseThrow(() -> new CustomException(
                        ErrorCode.URL_NOT_FOUND,
                        "Short URL '" + shortId + "' does not exist"
                ));

        mapping.setClicks(mapping.getClicks() + 1);
        urlMappingRepository.save(mapping);

        return mapping.getLongUrl();
    }

    public UrlResponse getStats(String shortId){

        UrlMapping mapping = urlMappingRepository.findByShortId(shortId)
                .orElseThrow(() -> new CustomException(
                        ErrorCode.URL_NOT_FOUND,
                        "Short URL '" + shortId + "' does not exist"
                ));

        return UrlResponse.builder()
                .longUrl(mapping.getLongUrl())
                .shortUrl(baseUrl + mapping.getShortId())
                .createdAt(mapping.getCreatedAt())
                .clicks(mapping.getClicks())
                .build();
    }
}
