package com.urlshortner.urlshortner;

import com.urlshortner.urlshortner.controller.RedirectController;
import com.urlshortner.urlshortner.service.UrlService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(RedirectController.class)
public class RedirectControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UrlService urlService;

    @Test
    void testRedirect_Success() throws Exception {

        String longUrl = "https://google.com";

        when(urlService.getLongUrlAndIncrement("abc123"))
                .thenReturn(longUrl);

        mockMvc.perform(get("/abc123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl(longUrl));

        // Verify service was called once
        verify(urlService).getLongUrlAndIncrement("abc123");
    }
}
