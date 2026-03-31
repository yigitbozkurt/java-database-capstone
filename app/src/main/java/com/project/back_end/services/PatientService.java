package com.project.back_end.services;

import com.project.back_end.models.Patient;
import com.project.back_end.repo.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private TokenService tokenService;

    public Patient registerPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    public ResponseEntity<?> validateLogin(String email, String password) {
        Map<String, Object> response = new HashMap<>();

        Optional<Patient> patientOpt = patientRepository.findByEmail(email);
        if (patientOpt.isEmpty()) {
            response.put("error", "Patient not found with the provided email");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }

        Patient patient = patientOpt.get();
        if (!patient.getPassword().equals(password)) {
            response.put("error", "Invalid password");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }

        String token = tokenService.generateToken(email);
        response.put("message", "Login successful");
        response.put("token", token);
        response.put("patient", patient);
        return ResponseEntity.ok(response);
    }
}
