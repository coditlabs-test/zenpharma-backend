package com.pharma.supplier.onboarding;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class OnboardingService {

    private static final Logger log = LoggerFactory.getLogger(OnboardingService.class);

    private final JdbcTemplate jdbc;

    public OnboardingService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void storeDistributor(String ref) {
        if (!ref.matches("[A-Z]{5}[0-9]{4}[A-Z]")) {
            throw new IllegalArgumentException("Invalid value");
        }
        jdbc.update("INSERT INTO distributors (ref) VALUES (?)", ref);
        log.info("Distributor saved ref={}", ref);
    }

    public void storePharmacist(String ref) {
        jdbc.update("INSERT INTO pharmacists (ref) VALUES (?)", ref);
        log.info("Pharmacist verified ref={}", ref);
    }

    public void storePreference(String ref) {
        jdbc.update("INSERT INTO dispatch_preferences (ref) VALUES (?)", ref);
        log.info("Dispatch preference saved ref={}", ref);
    }
}
