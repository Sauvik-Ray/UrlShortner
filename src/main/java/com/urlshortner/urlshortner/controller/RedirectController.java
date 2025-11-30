package com.urlshortner.urlshortner.controller;

import com.urlshortner.urlshortner.service.UrlService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.view.RedirectView;

@RestController
@RequiredArgsConstructor
public class RedirectController {

    private final UrlService urlService;
    private static final Logger logger = LoggerFactory.getLogger(RedirectController.class);

    @GetMapping("/{shortId}")
    public RedirectView redirect(@PathVariable String shortId) {
        logger.info("Redirect request received for {}", shortId);
        String longUrl = urlService.getLongUrlAndIncrement(shortId);
        logger.info("Redirected successfully to: {}", longUrl);
        return new RedirectView(longUrl);
    }
}
