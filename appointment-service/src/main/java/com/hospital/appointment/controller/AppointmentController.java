package com.hospital.appointment.controller;

import com.hospital.appointment.model.Appointment;
import com.hospital.appointment.model.DoctorDTO;
import com.hospital.appointment.service.AppointmentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @GetMapping("/")
    public String dashboard() {
        return "dashboard";
    }

    @GetMapping("/appointments")
    public String listAppointments(@RequestParam(required = false) String keyword, Model model) {
        List<Appointment> appointments = appointmentService.searchAppointments(keyword);

        // Fetch doctor names for each appointment via RestTemplate
        Map<Long, String> doctorNames = new HashMap<>();
        for (Appointment appt : appointments) {
            if (appt.getAppointment_doctor_id() != null) {
                doctorNames.computeIfAbsent(appt.getAppointment_doctor_id(), id -> {
                    DoctorDTO doc = appointmentService.getDoctorById(id);
                    return doc != null ? doc.getDoctors_name() : "Unknown";
                });
            }
        }

        model.addAttribute("appointments", appointments);
        model.addAttribute("doctorNames", doctorNames);
        model.addAttribute("keyword", keyword != null ? keyword : "");
        return "appointments";
    }

    @GetMapping("/appointments/add")
    public String showAddForm(Model model) {
        model.addAttribute("appointment", new Appointment());
        model.addAttribute("doctors", appointmentService.getAllDoctors());
        return "add-appointment";
    }

    @PostMapping("/appointments/add")
    public String addAppointments(@ModelAttribute Appointment appointment) {
        appointmentService.addAppointments(appointment);
        return "redirect:/appointments";
    }

    @GetMapping("/appointments/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Appointment appointment = appointmentService.getAppointmentById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found: " + id));
        model.addAttribute("appointment", appointment);
        model.addAttribute("doctors", appointmentService.getAllDoctors());
        return "edit-appointment";
    }

    @PostMapping("/appointments/edit/{id}")
    public String editAppointments(@PathVariable Long id, @ModelAttribute Appointment appointment) {
        appointmentService.editAppointments(id, appointment);
        return "redirect:/appointments";
    }

    @GetMapping("/appointments/delete/{id}")
    public String deleteAppointments(@PathVariable Long id) {
        appointmentService.deleteAppointments(id);
        return "redirect:/appointments";
    }

    // REST API endpoint
    @GetMapping("/api/appointments")
    @ResponseBody
    public List<Appointment> getAllAppointmentsApi() {
        return appointmentService.getAllAppointments();
    }

    @GetMapping("/api/appointments/{id}")
    @ResponseBody
    public Appointment getAppointmentApi(@PathVariable Long id) {
        return appointmentService.getAppointmentById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found: " + id));
    }
}
