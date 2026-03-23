package com.arati.urlshortener.service;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service
public class UrlService {

    private Map<String, String> urlMap = new HashMap<>();
    private String chars = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private Random random = new Random();

    public String generateShortCode() {
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            code.append(chars.charAt(random.nextInt(chars.length())));
        }
        return code.toString();
    }

    public String shortenUrl(String longUrl) {
        String code = generateShortCode();
        urlMap.put(code, longUrl);
        return code;
    }

    public String getLongUrl(String code) {
        return urlMap.get(code);
    }
}