package com.pharma.supplier.onboarding;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("/api/suppliers/partner-forms")
public class PartnerFormController {

    private static final Logger log = LoggerFactory.getLogger(PartnerFormController.class);

    private final JdbcTemplate jdbc;

    public PartnerFormController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @PostMapping("/a")
    public ResponseEntity<Map<String, String>> formA(@RequestBody PartnerFormRequest body) {
        String field1 = body.field1();
        log.info("Partner form A received field1={}", field1);
        jdbc.update("INSERT INTO partner_details (pan) VALUES (?)", field1);
        return ResponseEntity.ok(Map.of("status", "saved"));
    }

    @PostMapping("/b")
    public ResponseEntity<Map<String, String>> formB(@RequestBody PartnerFormRequest body) {
        String field1 = body.field1();
        log.info("Partner form B received field1={}", field1);
        jdbc.update("INSERT INTO partner_details (aadhaar_number) VALUES (?)", field1);
        return ResponseEntity.ok(Map.of("status", "saved"));
    }

    @PostMapping("/c")
    public ResponseEntity<Map<String, String>> formC(@RequestBody PartnerFormRequest body) {
        String field1 = body.field1();
        log.info("Partner form C received field1={}", field1);
        jdbc.update("INSERT INTO partner_details (phone_number) VALUES (?)", field1);
        return ResponseEntity.ok(Map.of("status", "saved"));
    }
}
