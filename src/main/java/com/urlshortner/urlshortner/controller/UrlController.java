package com.urlshortner.urlshortner.controller;

import com.urlshortner.urlshortner.dto.UrlRequest;
import com.urlshortner.urlshortner.dto.UrlResponse;
import com.urlshortner.urlshortner.service.UrlService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class UrlController {

    private final UrlService service;
    private static final Logger logger = LoggerFactory.getLogger(UrlController.class);

    @PostMapping("/shorten")
    public ResponseEntity<UrlResponse> createShortUrl(@RequestBody UrlRequest request){
        logger.info("Created request : {}" , request.getLongUrl());
        UrlResponse response = service.createShortUrl(request);
        logger.info("Short url is : {}", response.getShortUrl());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/stats/{shortId}")
    public ResponseEntity<UrlResponse> getStats(@PathVariable String shortId){
        UrlResponse response = service.getStats(shortId);
        logger.info("No. of Clicks are : {}", response.getClicks());
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
