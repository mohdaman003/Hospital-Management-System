package io.github.amanullah.hospitalsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import io.github.amanullah.hospitalsystem.entity.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment,Long> {
}
