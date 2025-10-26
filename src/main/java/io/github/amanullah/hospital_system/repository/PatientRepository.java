package io.github.amanullah.hospital_system.repository;

import io.github.amanullah.hospital_system.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
