package io.github.amanullah.hospital_system.service;

import io.github.amanullah.hospital_system.entity.Appointment;
import io.github.amanullah.hospital_system.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    //Add appointment
    public Appointment addAppointment(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    //Update appointment
    public Appointment updateAppointment(Long id, Appointment appointment) {
        Optional<Appointment> existing = appointmentRepository.findById(id);
        if (existing.isPresent()) {
            Appointment old = existing.get();
            old.setAppointmentDate(appointment.getAppointmentDate());
            old.setStatus(appointment.getStatus());
            old.setDoctor(appointment.getDoctor());
            old.setPatient(appointment.getPatient());
            return appointmentRepository.save(old);
        } else {
            throw new RuntimeException("Appointment not found with id " + id);
        }
    }

    //Delete appointment
    public void deleteAppointment(Long id) {
        appointmentRepository.deleteById(id);
    }

    //Get appointment by ID
    public Optional<Appointment> getAppointmentById(Long id) {
        return appointmentRepository.findById(id);
    }

    //Get all appointments
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }
}
