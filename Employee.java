package com.example.ems.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @Column(name = "employee_id", length = 20)
    @NotBlank(message = "Employee ID is required")
    @Size(max = 20, message = "Employee ID must be at most 20 characters")
    @Pattern(regexp = "^[A-Za-z0-9-]*$", message = "Use only letters, digits and hyphens")
    private String employeeId;

    @Column(nullable = false, length = 100)
    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must be at most 100 characters")
    private String name;

    @Column(nullable = false, unique = true, length = 100)
    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email address")
    @Size(max = 100)
    private String email;

    @Column(nullable = false, length = 15)
    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[0-9]{10,15}$", message = "Phone must be 10 to 15 digits")
    private String phone;

    @Column(nullable = false, length = 50)
    @NotBlank(message = "Department is required")
    @Size(max = 50)
    private String department;

    @Column(nullable = false, length = 50)
    @NotBlank(message = "Designation is required")
    @Size(max = 50)
    private String designation;

    @Column(nullable = false, precision = 12, scale = 2)
    @NotNull(message = "Salary is required")
    @DecimalMin(value = "0.01", message = "Salary must be greater than 0")
    @Digits(integer = 10, fraction = 2, message = "Salary has too many digits")
    private BigDecimal salary;

    @Column(name = "joining_date", nullable = false)
    @NotNull(message = "Joining date is required")
    private LocalDate joiningDate;

    @Column(nullable = false, length = 255)
    @NotBlank(message = "Address is required")
    @Size(max = 255)
    private String address;

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId == null ? null : employeeId.trim(); }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email == null ? null : email.trim(); }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone == null ? null : phone.trim(); }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }
    public BigDecimal getSalary() { return salary; }
    public void setSalary(BigDecimal salary) { this.salary = salary; }
    public LocalDate getJoiningDate() { return joiningDate; }
    public void setJoiningDate(LocalDate joiningDate) { this.joiningDate = joiningDate; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
