package com.example.employee.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer empId;
    @NotBlank(message = "Name cannot be null or blank")
    private String name;
    @NotBlank(message = "Email cannot be null or blank")
    @Email(message = "Email is not valid")
    private String emailId;
    @NotBlank(message = "Mobile Number cannot be  null or blank")
    @Size(min = 10,message = "Mobile Number length should 10")
    private String mobileNumber;
    @NotBlank(message = "Location cannot be null or blank")
    private String location;

    public Employee(){}

    public Employee(Integer empId, String name, String emailId, String mobileNumber, String location) {
        this.empId = empId;
        this.name = name;
        this.emailId = emailId;
        this.mobileNumber = mobileNumber;
        this.location = location;
    }

    public Integer getEmpId() {
        return empId;
    }

    public void setEmpId(Integer empId) {
        this.empId = empId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

}
