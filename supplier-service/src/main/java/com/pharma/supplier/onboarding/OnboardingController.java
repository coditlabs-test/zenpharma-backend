package com.pharma.supplier.onboarding;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("/api/suppliers")
public class OnboardingController {

    private final OnboardingService service;

    public OnboardingController(OnboardingService service) {
        this.service = service;
    }

    @PostMapping("/distributors")
    public ResponseEntity<Map<String, String>> distributor(@RequestBody OnboardingRequest body) {
        service.storeDistributor(body.ref());
        return ResponseEntity.ok(Map.of("status", "saved"));
    }

    @PostMapping("/pharmacists/verify")
    public ResponseEntity<Map<String, String>> pharmacist(@RequestBody OnboardingRequest body) {
        service.storePharmacist(body.ref());
        return ResponseEntity.ok(Map.of("status", "saved"));
    }

    @PostMapping("/dispatch-preferences")
    public ResponseEntity<Map<String, String>> preference(@RequestBody OnboardingRequest body) {
        service.storePreference(body.ref());
        return ResponseEntity.ok(Map.of("status", "saved"));
    }
}
