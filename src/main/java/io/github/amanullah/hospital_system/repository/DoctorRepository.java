package io.github.amanullah.hospital_system.repository;

import io.github.amanullah.hospital_system.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
