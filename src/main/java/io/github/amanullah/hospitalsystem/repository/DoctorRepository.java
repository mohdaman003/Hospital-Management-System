package io.github.amanullah.hospitalsystem.repository;

import io.github.amanullah.hospitalsystem.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
