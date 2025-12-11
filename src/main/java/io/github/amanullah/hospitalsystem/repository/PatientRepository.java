//package io.github.amanullah.hospitalsystem.repository;
//
//import io.github.amanullah.hospitalsystem.entity.Patient;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//public interface PatientRepository extends JpaRepository<Patient, Long> {
//}
//
//
//



package io.github.amanullah.hospitalsystem.repository;

import io.github.amanullah.hospitalsystem.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    // Search by first name (case-insensitive + partial)
    List<Patient> findByFirstNameContainingIgnoreCase(String firstName);

    // Search by last name
    List<Patient> findByLastNameContainingIgnoreCase(String lastName);

    // Search by date of birth
    List<Patient> findByDateOfBirth(LocalDate dateOfBirth);

    // Search by address
    List<Patient> findByAddressContainingIgnoreCase(String address);

    // Search by zip code
    List<Patient> findByZipCodeContainingIgnoreCase(String zipCode);

    // Partial name search → firstName OR lastName
    List<Patient> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String name1, String name2);
}
