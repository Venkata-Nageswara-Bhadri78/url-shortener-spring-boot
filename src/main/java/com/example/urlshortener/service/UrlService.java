package com.example.urlshortener.service;

import com.example.urlshortener.dto.CreateUrlRequest;
import com.example.urlshortener.dto.UrlResponse;
import com.example.urlshortener.entity.ShortUrl;
import com.example.urlshortener.exception.ResourceNotFoundException;
import com.example.urlshortener.repository.UrlRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.Random;

@Service
@RequiredArgsConstructor
public class UrlService {

    private final UrlRepository urlRepository;
    private static final String CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final int CODE_LENGTH = 6;
    private final Random random = new Random();

    @Transactional
    public UrlResponse createShortUrl(CreateUrlRequest request) {
        String shortCode = generateShortCode();
        
        ShortUrl shortUrl = new ShortUrl();
        shortUrl.setOriginalUrl(request.getUrl());
        shortUrl.setShortCode(shortCode);
        
        urlRepository.save(shortUrl);
        
        String baseUrl = ServletUriComponentsBuilder.fromCurrentContextPath().build().toUriString();
        String fullShortUrl = baseUrl + "/" + shortCode;

        return UrlResponse.builder()
                .shortCode(shortCode)
                .shortUrl(fullShortUrl)
                .build();
    }

    @Transactional
    public String getOriginalUrlAndIncrementClick(String shortCode) {
        ShortUrl shortUrl = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new ResourceNotFoundException("Short URL not found"));
        
        shortUrl.setClickCount(shortUrl.getClickCount() + 1);
        urlRepository.save(shortUrl);
        
        return shortUrl.getOriginalUrl();
    }

    public UrlResponse getUrlDetails(String shortCode) {
        ShortUrl shortUrl = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new ResourceNotFoundException("Short URL not found"));
        
        return UrlResponse.builder()
                .id(shortUrl.getId())
                .originalUrl(shortUrl.getOriginalUrl())
                .shortCode(shortUrl.getShortCode())
                .clickCount(shortUrl.getClickCount())
                .build();
    }

    private String generateShortCode() {
        String code;
        do {
            StringBuilder sb = new StringBuilder(CODE_LENGTH);
            for (int i = 0; i < CODE_LENGTH; i++) {
                sb.append(CHARS.charAt(random.nextInt(CHARS.length())));
            }
            code = sb.toString();
        } while (urlRepository.findByShortCode(code).isPresent());
        return code;
    }
}
