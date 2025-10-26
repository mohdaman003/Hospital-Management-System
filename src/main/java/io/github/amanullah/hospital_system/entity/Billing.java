package io.github.amanullah.hospital_system.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Billing {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double doctorFee;
    private double roomCharge;
    private double totalAmount;
    private String status;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;
}
