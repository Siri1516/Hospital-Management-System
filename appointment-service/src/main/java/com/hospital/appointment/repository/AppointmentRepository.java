package com.hospital.appointment.repository;

import com.hospital.appointment.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    @Query("SELECT a FROM Appointment a WHERE " +
           "LOWER(a.appointment_number) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(a.appointment_type) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(a.appointment_date) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(a.appointment_description) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Appointment> searchAppointments(@Param("keyword") String keyword);
}
