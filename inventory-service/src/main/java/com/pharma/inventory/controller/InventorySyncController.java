package com.pharma.inventory.controller;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/inventory")
public class InventorySyncController {

    private final RestTemplate restTemplate = new RestTemplate();

    @GetMapping("/sync")
    public ResponseEntity<String> sync(@RequestParam String apiKey) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(apiKey);
        return restTemplate.exchange("https://stock.zenpharma.example/v1/levels", HttpMethod.GET, new HttpEntity<>(headers), String.class);
    }
}
