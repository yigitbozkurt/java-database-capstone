package com.project.back_end.controllers;

import com.project.back_end.models.Appointment;
import com.project.back_end.services.AppointmentService;
import com.project.back_end.services.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private TokenService tokenService;

    // POST book an appointment
    @PostMapping
    public ResponseEntity<?> bookAppointment(
            @RequestHeader(value = "Authorization", required = false) String token,
            @Valid @RequestBody Appointment appointment) {

        if (token == null || !tokenService.validateToken(token.replace("Bearer ", ""))) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Invalid or missing token");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
        }

        Appointment saved = appointmentService.bookAppointment(appointment);
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Appointment booked successfully");
        response.put("appointment", saved);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // GET appointments by doctor and date
    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<?> getAppointmentsByDoctor(
            @PathVariable Long doctorId,
            @RequestParam(required = false) String date,
            @RequestHeader(value = "Authorization", required = false) String token) {

        if (token == null || !tokenService.validateToken(token.replace("Bearer ", ""))) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Invalid or missing token");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
        }

        List<Appointment> appointments = appointmentService.getAppointmentsByDoctorAndDate(doctorId, date);
        Map<String, Object> response = new HashMap<>();
        response.put("appointments", appointments);
        response.put("count", appointments.size());
        return ResponseEntity.ok(response);
    }

    // GET appointments by patient
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<?> getAppointmentsByPatient(
            @PathVariable Long patientId,
            @RequestHeader(value = "Authorization", required = false) String token) {

        if (token == null || !tokenService.validateToken(token.replace("Bearer ", ""))) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Invalid or missing token");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(error);
        }

        List<Appointment> appointments = appointmentService.getAppointmentsByPatient(patientId);
        Map<String, Object> response = new HashMap<>();
        response.put("appointments", appointments);
        response.put("count", appointments.size());
        return ResponseEntity.ok(response);
    }
}
