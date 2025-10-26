package io.github.amanullah.hospital_system.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String specialization;
    private int experience;
    private String availability;

    @OneToMany(mappedBy = "doctor")
    private List<Patient> Patients;
}
