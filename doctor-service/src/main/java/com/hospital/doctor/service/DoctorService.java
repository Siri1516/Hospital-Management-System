package com.hospital.doctor.service;

import com.hospital.doctor.model.Doctor;
import com.hospital.doctor.repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public Optional<Doctor> getDoctorById(Long id) {
        return doctorRepository.findById(id);
    }

    public Doctor addDoctors(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    public Doctor editDoctors(Long id, Doctor updatedDoctor) {
        updatedDoctor.setDoctors_id(id);
        return doctorRepository.save(updatedDoctor);
    }

    public void deleteDoctors(Long id) {
        doctorRepository.deleteById(id);
    }

    public List<Doctor> searchDoctors(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return doctorRepository.findAll();
        }
        return doctorRepository.searchDoctors(keyword.trim());
    }
}
