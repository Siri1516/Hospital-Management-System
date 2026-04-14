package com.hospital.patient.model;

import jakarta.persistence.*;

@Entity
@Table(name = "patients")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long patient_id;

    private String patient_name;
    private String patient_email;
    private String patient_mobile;
    private String patient_address;
    private String patient_username;
    private String patient_password;

    public Patient() {}

    public Long getPatient_id() { return patient_id; }
    public void setPatient_id(Long patient_id) { this.patient_id = patient_id; }

    public String getPatient_name() { return patient_name; }
    public void setPatient_name(String patient_name) { this.patient_name = patient_name; }

    public String getPatient_email() { return patient_email; }
    public void setPatient_email(String patient_email) { this.patient_email = patient_email; }

    public String getPatient_mobile() { return patient_mobile; }
    public void setPatient_mobile(String patient_mobile) { this.patient_mobile = patient_mobile; }

    public String getPatient_address() { return patient_address; }
    public void setPatient_address(String patient_address) { this.patient_address = patient_address; }

    public String getPatient_username() { return patient_username; }
    public void setPatient_username(String patient_username) { this.patient_username = patient_username; }

    public String getPatient_password() { return patient_password; }
    public void setPatient_password(String patient_password) { this.patient_password = patient_password; }
}
