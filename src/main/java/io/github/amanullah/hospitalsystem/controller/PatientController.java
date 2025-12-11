package io.github.amanullah.hospitalsystem.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.LocalDate;


import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import io.github.amanullah.hospitalsystem.entity.Patient;
import io.github.amanullah.hospitalsystem.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import io.swagger.v3.oas.annotations.Operation;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private static final Logger logger = LoggerFactory.getLogger(PatientController.class);

    @Autowired
    private PatientService patientService;

    @Operation(summary = "Add new patient", description = "Creates and saves a new patient record")
    @PostMapping
    public ResponseEntity<Patient> addPatient(@Valid @RequestBody Patient patient) {
        Patient savedPatient = patientService.addPatient(patient);
        return ResponseEntity.ok(savedPatient);
    }

    @Operation(summary = "Get all patients", description = "Returns a list of all patients")
    @GetMapping
    public ResponseEntity<List<Patient>> getAllPatients() {
        List<Patient> patients = patientService.getAllPatients();
        return ResponseEntity.ok(patients);
    }

    @Operation(summary = "Get patient by ID", description = "Returns a single patient by their ID")
    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatientById(@PathVariable Long id) {
        Optional<Patient> patientOpt = patientService.getPatientById(id);
        return patientOpt.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Update patient", description = "Updates an existing patient by ID")
    @PutMapping("/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable Long id, @Valid @RequestBody Patient patient) {
        Patient updatedPatient = patientService.updatePatient(id, patient);
        if (updatedPatient != null) {
            return ResponseEntity.ok(updatedPatient);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Delete patient", description = "Deletes a patient record by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/search")
    public ResponseEntity<List<Patient>> searchPatients(
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName,
            @RequestParam(required = false) String dateOfBirth,
            @RequestParam(required = false) String address,
            @RequestParam(required = false) String zipCode,
            @RequestParam(required = false) String partialName
    ) {

        LocalDate dob = null;

        if (dateOfBirth != null && !dateOfBirth.isEmpty()) {
            dob = LocalDate.parse(dateOfBirth);
        }

        List<Patient> result = patientService.searchPatients(
                firstName,
                lastName,
                dob,
                address,
                zipCode,
                partialName
        );

        return ResponseEntity.ok(result);
    }


}




