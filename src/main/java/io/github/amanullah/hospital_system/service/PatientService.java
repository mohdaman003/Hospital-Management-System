package io.github.amanullah.hospital_system.service;

import io.github.amanullah.hospital_system.entity.Doctor;
import io.github.amanullah.hospital_system.entity.Patient;
import io.github.amanullah.hospital_system.repository.DoctorRepository;
import io.github.amanullah.hospital_system.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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
}
