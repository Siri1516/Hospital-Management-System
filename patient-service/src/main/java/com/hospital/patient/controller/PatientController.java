package com.hospital.patient.controller;

import com.hospital.patient.model.Patient;
import com.hospital.patient.service.PatientService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping("/")
    public String dashboard() {
        return "dashboard";
    }

    @GetMapping("/patients")
    public String listPatients(@RequestParam(required = false) String keyword, Model model) {
        List<Patient> patients = patientService.searchPatient(keyword);
        model.addAttribute("patients", patients);
        model.addAttribute("keyword", keyword != null ? keyword : "");
        return "patients";
    }

    @GetMapping("/patients/add")
    public String showAddForm(Model model) {
        model.addAttribute("patient", new Patient());
        return "add-patient";
    }

    @PostMapping("/patients/add")
    public String addPatient(@ModelAttribute Patient patient) {
        patientService.addPatient(patient);
        return "redirect:/patients";
    }

    @GetMapping("/patients/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Patient patient = patientService.getPatientById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found: " + id));
        model.addAttribute("patient", patient);
        return "edit-patient";
    }

    @PostMapping("/patients/edit/{id}")
    public String editPatient(@PathVariable Long id, @ModelAttribute Patient patient) {
        patientService.editPatient(id, patient);
        return "redirect:/patients";
    }

    @GetMapping("/patients/delete/{id}")
    public String deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);
        return "redirect:/patients";
    }

    // REST API endpoints for inter-service communication
    @GetMapping("/api/patients")
    @ResponseBody
    public List<Patient> getAllPatientsApi() {
        return patientService.getAllPatients();
    }

    @GetMapping("/api/patients/{id}")
    @ResponseBody
    public Patient getPatientApi(@PathVariable Long id) {
        return patientService.getPatientById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found: " + id));
    }
}
