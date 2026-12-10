package com.pharma.inventory.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class ProductLookupController {

    private final JdbcTemplate jdbcTemplate;

    @GetMapping("/lookup/{name}")
    public ResponseEntity<List<Map<String, Object>>> lookup(@PathVariable String name) {
        return ResponseEntity.ok(jdbcTemplate.queryForList("SELECT * FROM inventory.inventory_items WHERE product_name = '" + name + "'"));
    }
}
