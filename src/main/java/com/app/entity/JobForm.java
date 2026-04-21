package com.app.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "job_form")
public class JobForm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

//    @NotBlank(message = "Name is required")
    private String name;

//    @NotBlank(message = "Phone is required")
//    @Size(min = 10, max = 10, message = "Phone must be 10 digits")
    private String phone;


//    @NotBlank(message = "Email is required")
//    @Email(message = "Invalid email")
    private String email;
//    @NotBlank(message = "Qualification is required")
    private String qualification;

//    @NotBlank(message = "Position is required")
    private String position;

//    @NotBlank(message = "Address is required")
    private String address;

    // Getters & Setters


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public JobForm(Long id, String name, String phone, String email, String qualification, String position, String address) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.qualification = qualification;
        this.position = position;
        this.address = address;
    }

    public JobForm() {
    }
}
