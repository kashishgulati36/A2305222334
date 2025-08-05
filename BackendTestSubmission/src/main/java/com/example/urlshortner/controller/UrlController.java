package com.example.urlshortner.controller;

import com.example.urlshortner.dto.UrlRequest;
import com.example.urlshortner.entity.UrlMapping;
import com.example.urlshortner.service.UrlService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
public class UrlController {

    @Autowired
    private UrlService service;

    @PostMapping("/shorten")
    public ResponseEntity<UrlMapping> shorten(@RequestBody UrlRequest req) {
        return ResponseEntity.ok(service.createShortUrl(req));
    }

    @GetMapping("/{code}")
    public void redirect(@PathVariable String code, HttpServletResponse response) throws IOException {
        String original = service.getOriginalUrl(code);
        response.sendRedirect(original);
    }
}
