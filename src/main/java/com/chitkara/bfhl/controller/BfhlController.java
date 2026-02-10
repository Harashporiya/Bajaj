package com.chitkara.bfhl.controller;

import com.chitkara.bfhl.model.ApiRequest;
import com.chitkara.bfhl.model.ApiResponse;
import com.chitkara.bfhl.service.BfhlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class BfhlController {

    @Autowired
    private BfhlService bfhlService;

    @Value("${chitkara.email}")
    private String officialEmail;

    @PostMapping("/bfhl")
    public ResponseEntity<Map<String, Object>> processBfhl(@RequestBody ApiRequest request) {
        try {
            if (request == null) {
                return createErrorResponse("Request body cannot be empty", HttpStatus.BAD_REQUEST);
            }

            int keyCount = 0;
            if (request.getFibonacci() != null) keyCount++;
            if (request.getPrime() != null) keyCount++;
            if (request.getLcm() != null) keyCount++;
            if (request.getHcf() != null) keyCount++;
            if (request.getAI() != null) keyCount++;

            if (keyCount == 0) {
                return createErrorResponse("Request must contain exactly one key: fibonacci, prime, lcm, hcf, or AI", HttpStatus.BAD_REQUEST);
            }

            if (keyCount > 1) {
                return createErrorResponse("Request must contain exactly one key, found " + keyCount, HttpStatus.BAD_REQUEST);
            }

            Object result = bfhlService.processRequest(request);
            return createSuccessResponse(result);

        } catch (IllegalArgumentException e) {
            return createErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return createErrorResponse("Internal server error: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> response = new HashMap<>();
        response.put("is_success", true);
        response.put("official_email", officialEmail);
        return ResponseEntity.ok(response);
    }

    private ResponseEntity<Map<String, Object>> createSuccessResponse(Object data) {
        Map<String, Object> response = new HashMap<>();
        response.put("is_success", true);
        response.put("official_email", officialEmail);
        response.put("data", data);
        return ResponseEntity.ok(response);
    }

    private ResponseEntity<Map<String, Object>> createErrorResponse(String message, HttpStatus status) {
        Map<String, Object> response = new HashMap<>();
        response.put("is_success", false);
        response.put("official_email", officialEmail);
        response.put("error", message);
        return ResponseEntity.status(status).body(response);
    }
}
