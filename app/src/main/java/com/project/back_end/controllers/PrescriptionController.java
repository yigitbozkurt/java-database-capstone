package com.project.back_end.controllers;

import com.project.back_end.models.Prescription;
import com.project.back_end.services.TokenService;
import com.project.back_end.repo.PrescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/prescriptions")
@CrossOrigin(origins = "*")
public class PrescriptionController {

    @Autowired
    private PrescriptionRepository prescriptionRepository;

    @Autowired
    private TokenService tokenService;

    // POST save a prescription
    @PostMapping
    public ResponseEntity<?> createPrescription(
            @RequestHeader(value = "Authorization", required = false) String token,
            @Valid @RequestBody Prescription prescription) {

        // Validate token
        if (token == null || !tokenService.validateToken(token.replace("Bearer ", ""))) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Invalid or missing authentication token");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
        }

        try {
            Prescription saved = prescriptionRepository.save(prescription);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Prescription created successfully");
            response.put("prescription", saved);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Failed to create prescription: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    // GET all prescriptions for a patient
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<?> getPrescriptionsByPatient(
            @PathVariable Long patientId,
            @RequestHeader(value = "Authorization", required = false) String token) {

        if (token == null || !tokenService.validateToken(token.replace("Bearer ", ""))) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Invalid or missing authentication token");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
        }

        Map<String, Object> response = new HashMap<>();
        response.put("prescriptions", prescriptionRepository.findByPatientId(patientId));
        return ResponseEntity.ok(response);
    }
}
