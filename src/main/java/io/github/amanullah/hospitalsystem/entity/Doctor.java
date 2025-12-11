package io.github.amanullah.hospitalsystem.entity;

import jakarta.persistence.*;
import lombok.Data;
import jakarta.validation.constraints.*;

import java.util.List;

@Entity
@Data
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Doctor name is required")
    private String name;

    @NotBlank(message = "Specialization is required")
    private String specialization;

    @Min(value = 1, message = "Experience must be at least 1 year")
    private int experience;

    @NotBlank(message = "Availability is required")
    private String availability;

    @OneToMany(mappedBy = "doctor")
    private List<Patient> Patients;
}
