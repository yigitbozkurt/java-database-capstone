package com.project.back_end.controllers;

import com.project.back_end.models.Doctor;
import com.project.back_end.services.DoctorService;
import com.project.back_end.services.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/doctors")
@CrossOrigin(origins = "*")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @Autowired
    private TokenService tokenService;

    // GET all doctors
    @GetMapping
    public ResponseEntity<?> getAllDoctors() {
        List<Doctor> doctors = doctorService.getAllDoctors();
        return ResponseEntity.ok(doctors);
    }

    // GET doctor availability by speciality and time
    @GetMapping("/availability")
    public ResponseEntity<?> getDoctorAvailability(
            @RequestParam(required = false) String speciality,
            @RequestParam(required = false) String date,
            @RequestHeader(value = "Authorization", required = false) String token) {

        if (token == null || !tokenService.validateToken(token.replace("Bearer ", ""))) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Invalid or missing token");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
        }

        List<Doctor> doctors = doctorService.getDoctorsBySpecialityAndTime(speciality, date);
        Map<String, Object> response = new HashMap<>();
        response.put("doctors", doctors);
        response.put("count", doctors.size());
        return ResponseEntity.ok(response);
    }

    // GET doctor by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getDoctorById(@PathVariable Long id) {
        Doctor doctor = doctorService.getDoctorById(id);
        if (doctor != null) {
            return ResponseEntity.ok(doctor);
        }
        Map<String, String> error = new HashMap<>();
        error.put("error", "Doctor not found");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    // POST login doctor
    @PostMapping("/login")
    public ResponseEntity<?> loginDoctor(@RequestBody Map<String, String> credentials) {
        return doctorService.validateLogin(credentials.get("email"), credentials.get("password"));
    }

    // POST add new doctor
    @PostMapping
    public ResponseEntity<?> addDoctor(@RequestBody Doctor doctor) {
        Doctor saved = doctorService.saveDoctor(doctor);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Doctor added successfully");
        response.put("doctor", saved);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
