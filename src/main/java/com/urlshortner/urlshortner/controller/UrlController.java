package com.urlshortner.urlshortner.controller;

import com.urlshortner.urlshortner.dto.UrlRequest;
import com.urlshortner.urlshortner.dto.UrlResponse;
import com.urlshortner.urlshortner.service.UrlService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class UrlController {

    private final UrlService service;

    @PostMapping("/shorten")
    public ResponseEntity<UrlResponse> createShortUrl(@RequestBody UrlRequest request){
        UrlResponse response = service.createShortUrl(request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/stats/{shortId}")
    public ResponseEntity<UrlResponse> getStats(@PathVariable String shortId){
        UrlResponse response = service.getStats(shortId);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
