//package io.github.amanullah.hospital_system.controller;
//
//import jakarta.validation.Valid;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
//import io.github.amanullah.hospital_system.entity.Appointment;
//import io.github.amanullah.hospital_system.service.AppointmentService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/appointments")
//@CrossOrigin("*")
//public class AppointmentController {
//
//    private static final Logger logger = LoggerFactory.getLogger(PatientController.class);
//
//
//    @Autowired
//    private AppointmentService appointmentService;
//
//    //Add appointment
//    @PostMapping
//    public ResponseEntity<Appointment> addAppointment(@Valid @RequestBody Appointment appointment) {
//        Appointment saved = appointmentService.addAppointment(appointment);
//        return ResponseEntity.ok(saved);
//    }
//
//    //Update appointment
//    @PutMapping("/{id}")
//    public ResponseEntity<Appointment> updateAppointment(
//            @PathVariable Long id,@Valid
//            @RequestBody Appointment appointment) {
//        Appointment updated = appointmentService.updateAppointment(id, appointment);
//        return ResponseEntity.ok(updated);
//    }
//
//    //Delete appointment
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteAppointment(@PathVariable Long id) {
//        appointmentService.deleteAppointment(id);
//        return ResponseEntity.noContent().build();
//    }
//
//    //Get appointment by ID
//    @GetMapping("/{id}")
//    public ResponseEntity<Appointment> getAppointmentById(@PathVariable Long id) {
//        return appointmentService.getAppointmentById(id)
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }
//
//    //Get all appointments
//    @GetMapping
//    public ResponseEntity<List<Appointment>> getAllAppointments() {
//        return ResponseEntity.ok(appointmentService.getAllAppointments());
//    }
//}
package io.github.amanullah.hospitalsystem.controller;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import io.github.amanullah.hospitalsystem.entity.Appointment;
import io.github.amanullah.hospitalsystem.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin("*")
public class AppointmentController {

    private static final Logger logger = LoggerFactory.getLogger(AppointmentController.class);

    @Autowired
    private AppointmentService appointmentService;

    // Add appointment
    @PostMapping
    public ResponseEntity<Appointment> addAppointment(@Valid @RequestBody Appointment appointment) {
        Appointment saved = appointmentService.addAppointment(appointment);
        return ResponseEntity.ok(saved);
    }

    // Update appointment
    @PutMapping("/{id}")
    public ResponseEntity<Appointment> updateAppointment(
            @PathVariable Long id,
            @Valid @RequestBody Appointment appointment) {
        Appointment updated = appointmentService.updateAppointment(id, appointment);
        return ResponseEntity.ok(updated);
    }

    // Delete appointment
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAppointment(@PathVariable Long id) {
        appointmentService.deleteAppointment(id);
        return ResponseEntity.noContent().build();
    }

    // Get appointment by ID
    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getAppointmentById(@PathVariable Long id) {
        return appointmentService.getAppointmentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Get all appointments
    @GetMapping
    public ResponseEntity<List<Appointment>> getAllAppointments() {
        return ResponseEntity.ok(appointmentService.getAllAppointments());
    }
}
