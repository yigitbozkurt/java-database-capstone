package com.project.back_end.services;

import com.project.back_end.models.Doctor;
import com.project.back_end.repo.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private TokenService tokenService;

    /**
     * Returns available time slots for a doctor on a given date.
     * Filters doctors by speciality and returns their available times.
     *
     * @param speciality the medical speciality to filter by
     * @param date the date to check availability (optional)
     * @return list of doctors matching the criteria with available times
     */
    public List<Doctor> getDoctorsBySpecialityAndTime(String speciality, String date) {
        List<Doctor> doctors;

        if (speciality != null && !speciality.isEmpty()) {
            doctors = doctorRepository.findBySpecialityIgnoreCase(speciality);
        } else {
            doctors = doctorRepository.findAll();
        }

        // If date is provided, filter doctors who have available times
        if (date != null && !date.isEmpty()) {
            doctors = doctors.stream()
                    .filter(d -> d.getAvailableTimes() != null && !d.getAvailableTimes().isEmpty())
                    .collect(Collectors.toList());
        }

        return doctors;
    }

    /**
     * Returns available time slots for a specific doctor on a given date.
     *
     * @param doctorId the ID of the doctor
     * @param date the date to check availability
     * @return list of available time strings
     */
    public List<String> getAvailableTimeSlots(Long doctorId, String date) {
        Optional<Doctor> doctorOpt = doctorRepository.findById(doctorId);
        if (doctorOpt.isPresent()) {
            Doctor doctor = doctorOpt.get();
            return doctor.getAvailableTimes();
        }
        return List.of();
    }

    /**
     * Validates doctor login credentials and returns a structured response
     * containing the JWT token and doctor information on success.
     *
     * @param email the doctor's email
     * @param password the doctor's password
     * @return ResponseEntity with token and doctor info or error message
     */
    public ResponseEntity<?> validateLogin(String email, String password) {
        Map<String, Object> response = new HashMap<>();

        Optional<Doctor> doctorOpt = doctorRepository.findByEmail(email);
        if (doctorOpt.isEmpty()) {
            response.put("error", "Doctor not found with the provided email");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }

        Doctor doctor = doctorOpt.get();
        if (!doctor.getPassword().equals(password)) {
            response.put("error", "Invalid password");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }

        String token = tokenService.generateToken(email);
        response.put("message", "Login successful");
        response.put("token", token);
        response.put("doctor", doctor);
        return ResponseEntity.ok(response);
    }

    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id).orElse(null);
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public Doctor saveDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }
}
