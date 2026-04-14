package com.hospital.appointment.service;

import com.hospital.appointment.model.Appointment;
import com.hospital.appointment.model.DoctorDTO;
import com.hospital.appointment.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final RestTemplate restTemplate;

    @Value("${doctor.service.url}")
    private String doctorServiceUrl;

    public AppointmentService(AppointmentRepository appointmentRepository, RestTemplate restTemplate) {
        this.appointmentRepository = appointmentRepository;
        this.restTemplate = restTemplate;
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public Optional<Appointment> getAppointmentById(Long id) {
        return appointmentRepository.findById(id);
    }

    public Appointment addAppointments(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    public Appointment editAppointments(Long id, Appointment updatedAppointment) {
        updatedAppointment.setAppointment_id(id);
        return appointmentRepository.save(updatedAppointment);
    }

    public void deleteAppointments(Long id) {
        appointmentRepository.deleteById(id);
    }

    public List<Appointment> searchAppointments(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return appointmentRepository.findAll();
        }
        return appointmentRepository.searchAppointments(keyword.trim());
    }

    public DoctorDTO getDoctorById(Long doctorId) {
        try {
            String url = doctorServiceUrl + "/api/doctors/" + doctorId;
            return restTemplate.getForObject(url, DoctorDTO.class);
        } catch (RestClientException e) {
            DoctorDTO fallback = new DoctorDTO();
            fallback.setDoctors_id(doctorId);
            fallback.setDoctors_name("Doctor Service Unavailable");
            return fallback;
        }
    }

    public List<DoctorDTO> getAllDoctors() {
        try {
            String url = doctorServiceUrl + "/api/doctors";
            DoctorDTO[] doctors = restTemplate.getForObject(url, DoctorDTO[].class);
            return doctors != null ? List.of(doctors) : List.of();
        } catch (RestClientException e) {
            return List.of();
        }
    }
}
