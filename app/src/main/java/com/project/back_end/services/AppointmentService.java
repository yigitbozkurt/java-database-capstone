package com.project.back_end.services;

import com.project.back_end.models.Appointment;
import com.project.back_end.repo.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    /**
     * Books a new appointment by saving it to the database.
     * Sets the status to SCHEDULED if not already set.
     *
     * @param appointment the appointment to book
     * @return the saved appointment
     */
    public Appointment bookAppointment(Appointment appointment) {
        if (appointment.getStatus() == null || appointment.getStatus().isEmpty()) {
            appointment.setStatus("SCHEDULED");
        }
        return appointmentRepository.save(appointment);
    }

    /**
     * Retrieves all appointments for a specific doctor on a given date.
     * If no date is provided, returns all appointments for the doctor.
     *
     * @param doctorId the ID of the doctor
     * @param date the date string in yyyy-MM-dd format (optional)
     * @return list of appointments matching the criteria
     */
    public List<Appointment> getAppointmentsByDoctorAndDate(Long doctorId, String date) {
        if (date != null && !date.isEmpty()) {
            LocalDate localDate = LocalDate.parse(date, DateTimeFormatter.ISO_LOCAL_DATE);
            LocalDateTime startOfDay = localDate.atStartOfDay();
            LocalDateTime endOfDay = localDate.atTime(23, 59, 59);
            return appointmentRepository.findByDoctorIdAndAppointmentTimeBetween(doctorId, startOfDay, endOfDay);
        }
        return appointmentRepository.findByDoctorId(doctorId);
    }

    /**
     * Retrieves all appointments for a specific patient.
     *
     * @param patientId the ID of the patient
     * @return list of appointments for the patient
     */
    public List<Appointment> getAppointmentsByPatient(Long patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }

    /**
     * Retrieves all appointments in the system.
     *
     * @return list of all appointments
     */
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }
}
