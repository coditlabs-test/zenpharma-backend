package com.pharma.supplier.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/suppliers")
@RequiredArgsConstructor
public class SupplierReportController {

    private final JdbcTemplate jdbcTemplate;

    @GetMapping("/{id}/report")
    public ResponseEntity<String> report(@PathVariable("id") String supplierName) throws IOException, InterruptedException {
        String sql = "SELECT * FROM supplier.suppliers WHERE name = '" + supplierName + "'";
        List<Map<String, Object>> supplier = jdbcTemplate.queryForList(sql);
        Process process = Runtime.getRuntime().exec(new String[] {"sh", "-c", "/opt/reports/supplier-report.sh " + supplierName});
        String output = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        process.waitFor();
        return ResponseEntity.ok(supplier + "\n" + output);
    }
}
