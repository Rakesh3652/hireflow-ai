package com.hireflow.controller;

import com.hireflow.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Health checks for the API and its database.
 */
@RestController
@RequestMapping("/system")
@RequiredArgsConstructor
@Tag(name = "System", description = "Health checks for the API and the database")
public class SystemController {

    private final JdbcTemplate jdbcTemplate;

    @GetMapping("/ping")
    @Operation(summary = "Check that the API is running")
    public ResponseEntity<ApiResponse> ping() {
        return ResponseEntity.ok(new ApiResponse("HireFlow API is running"));
    }

    @GetMapping("/db")
    @Operation(summary = "Check the database connection and pgvector")
    public ResponseEntity<ApiResponse> database() {
        String postgresVersion = jdbcTemplate.queryForObject("SHOW server_version", String.class);
        String vectorVersion = jdbcTemplate.queryForObject(
                "SELECT extversion FROM pg_extension WHERE extname = 'vector'", String.class);
        return ResponseEntity.ok(
                new ApiResponse("PostgreSQL " + postgresVersion + " with pgvector " + vectorVersion));
    }
}