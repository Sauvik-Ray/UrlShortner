package com.urlshortner.urlshortner.controller;

import com.urlshortner.urlshortner.service.UrlService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.view.RedirectView;

@RestController
@RequiredArgsConstructor
public class RedirectController {

    private final UrlService urlService;

    @GetMapping("/{shortId}")
    public RedirectView redirect(@PathVariable String shortId) {
        String longUrl = urlService.getLongUrlAndIncrement(shortId);
        return new RedirectView(longUrl);
    }
}
