package com.pharma.supplier.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("/api/suppliers")
public class PartnerController {

    private static final Logger log = LoggerFactory.getLogger(PartnerController.class);

    private final JdbcTemplate jdbc;

    public PartnerController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // Case 1: the format check is here, in the backend
    @PostMapping("/distributors")
    public void distributor(@RequestBody Map<String, String> body) {
        storeDistributor(body.get("ref"));
    }

    void storeDistributor(String ref) {
        if (!ref.matches("[A-Z]{5}[0-9]{4}[A-Z]")) {
            throw new IllegalArgumentException("Invalid value");
        }
        jdbc.update("INSERT INTO partner_refs (ref) VALUES (?)", ref);
        log.info("Distributor ref={}", ref);
    }

    // Case 2: checked in the frontend, sent with axios
    @PostMapping("/pharmacists")
    public void pharmacist(@RequestBody Map<String, String> body) {
        jdbc.update("INSERT INTO partner_refs (ref) VALUES (?)", body.get("ref"));
        log.info("Pharmacist ref={}", body.get("ref"));
    }

    // Case 3: checked in the frontend, sent with fetch
    @PostMapping("/dispatch")
    public void dispatch(@RequestBody Map<String, String> body) {
        jdbc.update("INSERT INTO partner_refs (ref) VALUES (?)", body.get("ref"));
        log.info("Dispatch ref={}", body.get("ref"));
    }

    // Case 4: the frontend form; the database columns name the data
    @PostMapping("/partner-form")
    public void partnerForm(@RequestBody Map<String, String> body) {
        jdbc.update("INSERT INTO partner_details (pan, aadhaar_number, phone_number) VALUES (?, ?, ?)",
                body.get("field1"), body.get("field2"), body.get("field3"));
        log.info("Partner form field1={} field2={} field3={}", body.get("field1"), body.get("field2"), body.get("field3"));
    }
}
