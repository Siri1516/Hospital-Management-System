package com.hospital.doctor.repository;

import com.hospital.doctor.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    @Query("SELECT d FROM Doctor d WHERE " +
           "LOWER(d.doctors_name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(d.doctors_email) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(d.doctors_mobile) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(d.doctors_username) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Doctor> searchDoctors(@Param("keyword") String keyword);
}
