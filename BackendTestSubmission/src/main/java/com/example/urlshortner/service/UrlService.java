package com.example.urlshortner.service;

import com.example.urlshortner.dto.UrlRequest;
import com.example.urlshortner.entity.UrlMapping;
import com.example.urlshortner.repository.UrlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class UrlService {

    @Autowired
    private UrlRepository repo;

    public UrlMapping createShortUrl(UrlRequest req) {
        String code = req.customCode != null ? req.customCode : UUID.randomUUID().toString().substring(0, 6);
        if (repo.existsById(code)) throw new RuntimeException("Shortcode already exists");

        UrlMapping map = new UrlMapping();
        map.setShortcode(code);
        map.setOriginalUrl(req.url);
        map.setValidityMinutes(req.validityMinutes != null ? req.validityMinutes : 30);
        map.setCreatedAt(LocalDateTime.now());

        return repo.save(map);
    }

    public String getOriginalUrl(String code) {
        Optional<UrlMapping> opt = repo.findById(code);
        if (opt.isEmpty()) throw new RuntimeException("Shortcode not found");

        UrlMapping map = opt.get();
        if (map.getCreatedAt().plusMinutes(map.getValidityMinutes()).isBefore(LocalDateTime.now()))
            throw new RuntimeException("Link expired");

        map.setRedirectCount(map.getRedirectCount() + 1);
        repo.save(map);

        return map.getOriginalUrl();
    }
}
