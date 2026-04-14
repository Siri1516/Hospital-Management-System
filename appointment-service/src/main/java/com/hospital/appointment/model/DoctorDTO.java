package com.hospital.appointment.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class DoctorDTO {

    private Long doctors_id;
    private String doctors_name;
    private String doctors_email;
    private String doctors_mobile;
    private String doctors_username;
    private String doctors_address;

    public DoctorDTO() {}

    public Long getDoctors_id() { return doctors_id; }
    public void setDoctors_id(Long doctors_id) { this.doctors_id = doctors_id; }

    public String getDoctors_name() { return doctors_name; }
    public void setDoctors_name(String doctors_name) { this.doctors_name = doctors_name; }

    public String getDoctors_email() { return doctors_email; }
    public void setDoctors_email(String doctors_email) { this.doctors_email = doctors_email; }

    public String getDoctors_mobile() { return doctors_mobile; }
    public void setDoctors_mobile(String doctors_mobile) { this.doctors_mobile = doctors_mobile; }

    public String getDoctors_username() { return doctors_username; }
    public void setDoctors_username(String doctors_username) { this.doctors_username = doctors_username; }

    public String getDoctors_address() { return doctors_address; }
    public void setDoctors_address(String doctors_address) { this.doctors_address = doctors_address; }
}
