package io.github.amanullah.hospitalsystem.entity;

import jakarta.persistence.*;
import lombok.Data;
import jakarta.validation.constraints.*;

@Entity
@Data
public class Billing {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @PositiveOrZero(message = "Doctor fee cannot be negative")
    private double doctorFee;

    @PositiveOrZero(message = "Room charge cannot be negative")
    private double roomCharge;

    @PositiveOrZero(message = "Total amount cannot be negative")
    private double totalAmount;

    @NotBlank(message = "Status cannot be blank")
    private String status;

    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    @NotNull(message = "Patient information is required")
    private Patient patient;
}
