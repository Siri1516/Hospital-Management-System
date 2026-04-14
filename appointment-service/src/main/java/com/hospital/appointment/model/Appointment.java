package com.hospital.appointment.model;

import jakarta.persistence.*;

@Entity
@Table(name = "appointments")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long appointment_id;

    private String appointment_number;
    private String appointment_type;
    private String appointment_date;
    private String appointment_description;
    private Long appointment_doctor_id;

    public Appointment() {}

    public Long getAppointment_id() { return appointment_id; }
    public void setAppointment_id(Long appointment_id) { this.appointment_id = appointment_id; }

    public String getAppointment_number() { return appointment_number; }
    public void setAppointment_number(String appointment_number) { this.appointment_number = appointment_number; }

    public String getAppointment_type() { return appointment_type; }
    public void setAppointment_type(String appointment_type) { this.appointment_type = appointment_type; }

    public String getAppointment_date() { return appointment_date; }
    public void setAppointment_date(String appointment_date) { this.appointment_date = appointment_date; }

    public String getAppointment_description() { return appointment_description; }
    public void setAppointment_description(String appointment_description) { this.appointment_description = appointment_description; }

    public Long getAppointment_doctor_id() { return appointment_doctor_id; }
    public void setAppointment_doctor_id(Long appointment_doctor_id) { this.appointment_doctor_id = appointment_doctor_id; }
}
