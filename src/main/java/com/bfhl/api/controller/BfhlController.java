package com.bfhl.api.controller;

import com.bfhl.api.dto.BfhlRequest;
import com.bfhl.api.dto.BfhlResponse;
import com.bfhl.api.service.GeminiService;
import com.bfhl.api.service.MathService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
public class BfhlController {

    @Autowired
    private MathService mathService;

    @Autowired
    private GeminiService geminiService;

    @Value("${official.email}")
    private String officialEmail;

    @PostMapping("/bfhl")
    public ResponseEntity<BfhlResponse> processBfhl(@RequestBody BfhlRequest request) {

        Object data = null;

        if (request.getFibonacci() != null) {

            data = mathService.generateFibonacci(request.getFibonacci());

        } else if (request.getPrime() != null) {

            data = mathService.filterPrimes(request.getPrime());

        } else if (request.getLcm() != null) {

            data = mathService.calculateLCM(request.getLcm());

        } else if (request.getHcf() != null) {

            data = mathService.calculateHCF(request.getHcf());

        } else if (request.getAI() != null && !request.getAI().isEmpty()) {

            data = geminiService.getAIAnswer(request.getAI());

        } else {

            throw new IllegalArgumentException(
                    "Invalid request: must contain one of fibonacci, prime, lcm, hcf, or AI");
        }

        BfhlResponse response = new BfhlResponse(true, officialEmail, data);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/health")
    public ResponseEntity<BfhlResponse> health() {
        BfhlResponse response = new BfhlResponse(true, officialEmail);
        return ResponseEntity.ok(response);
    }
}
