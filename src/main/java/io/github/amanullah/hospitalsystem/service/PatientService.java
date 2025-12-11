package io.github.amanullah.hospitalsystem.service;

import io.github.amanullah.hospitalsystem.entity.Doctor;
import io.github.amanullah.hospitalsystem.entity.Patient;
import io.github.amanullah.hospitalsystem.repository.DoctorRepository;
import io.github.amanullah.hospitalsystem.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.time.LocalDate;


@Service
public class PatientService {

    @Autowired
    private PatientRepository repo;
    @Autowired
    private DoctorRepository doctorRepo;

    // Add patient
//    public Patient addPatient(Patient p) {
//        return repo.save(p);
//    }

    // Get all patients
    public List<Patient> getAllPatients() {
        return repo.findAll();
    }

    //Get patient by ID
    public Optional<Patient> getPatientById(Long id) {
        return repo.findById(id);
    }

    //Update patient
    public Patient updatePatient(Long id, Patient updatedPatient) {
        if (repo.existsById(id)) {
            updatedPatient.setId(id);
            return repo.save(updatedPatient);
        }
        return null;
    }

    //Delete patient
    public void deletePatient(Long id) {
        repo.deleteById(id);
    }


    // Add patient with proper doctor reference
    public Patient addPatient(Patient patient) {
        Doctor doc = doctorRepo.findById(patient.getDoctor().getId())
                .orElseThrow(() -> new RuntimeException("Doctor not found"));
        patient.setDoctor(doc);
        return repo.save(patient);
    }






    public List<Patient> searchPatients(
            String firstName,
            String lastName,
            LocalDate dateOfBirth,
            String address,
            String zipCode,
            String partialName
    ) {

        // If partial name search
        if (partialName != null && !partialName.isEmpty()) {
            return repo.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
                    partialName, partialName
            );
        }

        // If first name
        if (firstName != null && !firstName.isEmpty()) {
            return repo.findByFirstNameContainingIgnoreCase(firstName);
        }

        // If last name
        if (lastName != null && !lastName.isEmpty()) {
            return repo.findByLastNameContainingIgnoreCase(lastName);
        }

        // If DOB
        if (dateOfBirth != null) {
            return repo.findByDateOfBirth(dateOfBirth);
        }

        // If address
        if (address != null && !address.isEmpty()) {
            return repo.findByAddressContainingIgnoreCase(address);
        }

        // If zip code
        if (zipCode != null && !zipCode.isEmpty()) {
            return repo.findByZipCodeContainingIgnoreCase(zipCode);
        }

        // If nothing passed → return all patients
        return repo.findAll();
    }




}















