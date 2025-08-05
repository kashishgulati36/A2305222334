package com.example.urlshortner.repository;

import com.example.urlshortner.entity.UrlMapping;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UrlRepository extends JpaRepository<UrlMapping, String> {}
