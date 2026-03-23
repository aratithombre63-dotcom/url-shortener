package com.arati.urlshortener.controller;

import com.arati.urlshortener.service.UrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import org.springframework.ui.Model;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@Controller
public class UrlController {

    @Autowired
    private UrlService urlService;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/shorten")
    public String shorten(@RequestParam String url, Model model) {
        String code = urlService.shortenUrl(url);
        String shortUrl = "http://localhost:8080/" + code;

        model.addAttribute("shortUrl", shortUrl);
        return "result";
    }

    @GetMapping("/{code}")
    public void redirect(@PathVariable String code, HttpServletResponse response) throws IOException {
        String longUrl = urlService.getLongUrl(code);

        if (longUrl != null) {
            response.sendRedirect(longUrl);
        } else {
            response.sendError(404);
        }
    }
}