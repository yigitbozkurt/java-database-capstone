package com.project.back_end.repo;

import com.project.back_end.models.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    /**
     * Retrieves a patient by their email address using a derived query method.
     *
     * @param email the email address to search for
     * @return an Optional containing the patient if found
     */
    Optional<Patient> findByEmail(String email);

    /**
     * Retrieves a patient using either email or phone number.
     * Uses a custom JPQL query to search by either field.
     *
     * @param email the email address to search for
     * @param phone the phone number to search for
     * @return an Optional containing the patient if found
     */
    @Query("SELECT p FROM Patient p WHERE p.email = :email OR p.phone = :phone")
    Optional<Patient> findByEmailOrPhone(@Param("email") String email, @Param("phone") String phone);
}
