package com.hospital.doctor.controller;

import com.hospital.doctor.model.Doctor;
import com.hospital.doctor.service.DoctorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping("/")
    public String dashboard() {
        return "dashboard";
    }

    @GetMapping("/doctors")
    public String listDoctors(@RequestParam(required = false) String keyword, Model model) {
        List<Doctor> doctors = doctorService.searchDoctors(keyword);
        model.addAttribute("doctors", doctors);
        model.addAttribute("keyword", keyword != null ? keyword : "");
        return "doctors";
    }

    @GetMapping("/doctors/add")
    public String showAddForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "add-doctor";
    }

    @PostMapping("/doctors/add")
    public String addDoctors(@ModelAttribute Doctor doctor) {
        doctorService.addDoctors(doctor);
        return "redirect:/doctors";
    }

    @GetMapping("/doctors/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Doctor doctor = doctorService.getDoctorById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found: " + id));
        model.addAttribute("doctor", doctor);
        return "edit-doctor";
    }

    @PostMapping("/doctors/edit/{id}")
    public String editDoctors(@PathVariable Long id, @ModelAttribute Doctor doctor) {
        doctorService.editDoctors(id, doctor);
        return "redirect:/doctors";
    }

    @GetMapping("/doctors/delete/{id}")
    public String deleteDoctors(@PathVariable Long id) {
        doctorService.deleteDoctors(id);
        return "redirect:/doctors";
    }

    // REST API endpoints — consumed by appointment-service via RestTemplate
    @GetMapping("/api/doctors")
    @ResponseBody
    public List<Doctor> getAllDoctorsApi() {
        return doctorService.getAllDoctors();
    }

    @GetMapping("/api/doctors/{id}")
    @ResponseBody
    public Doctor getDoctorApi(@PathVariable Long id) {
        return doctorService.getDoctorById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found: " + id));
    }
}
