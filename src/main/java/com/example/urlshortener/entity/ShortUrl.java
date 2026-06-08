package com.example.urlshortener.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "shortened_urls")
@Data
public class ShortUrl {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, columnDefinition = "TEXT", name = "original_url")
    private String originalUrl;

    @Column(nullable = false, unique = true, length = 20, name = "short_code")
    private String shortCode;

    @Column(columnDefinition = "BIGINT DEFAULT 0", name = "click_count")
    private Long clickCount = 0L;

    @CreationTimestamp
    @Column(updatable = false, name = "created_at")
    private LocalDateTime createdAt;
}
