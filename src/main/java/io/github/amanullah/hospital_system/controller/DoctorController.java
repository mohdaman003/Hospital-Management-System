package io.github.amanullah.hospital_system.controller;

import io.github.amanullah.hospital_system.entity.Doctor;
import io.github.amanullah.hospital_system.repository.DoctorRepository;
import io.github.amanullah.hospital_system.entity.Patient;
import io.github.amanullah.hospital_system.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    @Autowired
    private DoctorRepository doctorRepository;


    @Autowired
    private PatientRepository patientRepository;

    // 1. Get all doctors
    @GetMapping
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    // 2. Get doctor by id
    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable Long id) {
        return doctorRepository.findById(id).orElse(null);
    }

    // 3. Create new doctor
    @PostMapping
    public Doctor createDoctor(@RequestBody Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    // 4. Update doctor
    @PutMapping("/{id}")
    public Doctor updateDoctor(@PathVariable Long id, @RequestBody Doctor doctorDetails) {
        Optional<Doctor> optionalDoctor = doctorRepository.findById(id);
        if (optionalDoctor.isPresent()) {
            Doctor doctor = optionalDoctor.get();
            doctor.setName(doctorDetails.getName());
            doctor.setSpecialization(doctorDetails.getSpecialization());
            doctor.setExperience(doctorDetails.getExperience());
            doctor.setAvailability(doctorDetails.getAvailability());
            return doctorRepository.save(doctor);
        } else {
            return null; // ya custom exception throw kar sakte ho
        }
    }

    // 5. Delete doctor
    @DeleteMapping("/{id}")
    public String deleteDoctor(@PathVariable Long id) {
        doctorRepository.deleteById(id);
        return "Doctor deleted with id: " + id;
    }




    // 6.Add patient to a doctor
    @PostMapping("/{doctorId}/patients")
    public Patient addPatientToDoctor(@PathVariable Long doctorId, @RequestBody Patient patient) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        // Patient me doctor set karo
        patient.setDoctor(doctor);

        // Save patient
        return patientRepository.save(patient);
    }

}
