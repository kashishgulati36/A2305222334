package com.example.urlshortner.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class UrlMapping {

    @Id
    private String shortcode;

    private String originalUrl;
    private LocalDateTime createdAt = LocalDateTime.now();
    private int validityMinutes = 30;
    private int redirectCount = 0;

    // Getters and Setters

    public String getShortcode() {
        return shortcode;
    }

    public void setShortcode(String shortcode) {
        this.shortcode = shortcode;
    }

    public String getOriginalUrl() {
        return originalUrl;
    }

    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public int getValidityMinutes() {
        return validityMinutes;
    }

    public void setValidityMinutes(int validityMinutes) {
        this.validityMinutes = validityMinutes;
    }

    public int getRedirectCount() {
        return redirectCount;
    }

    public void setRedirectCount(int redirectCount) {
        this.redirectCount = redirectCount;
    }
}
