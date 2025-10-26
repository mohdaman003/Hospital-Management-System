package io.github.amanullah.hospital_system.entity;

import jakarta.persistence.*;

@Entity
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String roomType; // ICU/General/Private
    private String status;   // Available/Occupied

    @OneToOne
    @JoinColumn(name = "patient_id", nullable = true)
    private Patient patient;
}
