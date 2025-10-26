package io.github.amanullah.hospital_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import io.github.amanullah.hospital_system.entity.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment,Long> {
}
