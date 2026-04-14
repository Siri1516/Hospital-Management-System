package com.hospital.patient.repository;

import com.hospital.patient.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    @Query("SELECT p FROM Patient p WHERE " +
           "LOWER(p.patient_name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(p.patient_email) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(p.patient_mobile) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(p.patient_username) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Patient> searchPatients(@Param("keyword") String keyword);
}
