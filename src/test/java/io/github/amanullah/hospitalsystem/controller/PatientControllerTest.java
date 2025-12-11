package io.github.amanullah.hospitalsystem.controller;

import io.github.amanullah.hospitalsystem.entity.Patient;
import io.github.amanullah.hospitalsystem.service.PatientService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

public class PatientControllerTest {

    @Mock
    private PatientService patientService;

    @InjectMocks
    private PatientController patientController;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    // ---------- 1. Add Patient ----------
    @Test
    void testAddPatient() {
        Patient patient = new Patient();
        patient.setName("Aman");

        when(patientService.addPatient(any(Patient.class))).thenReturn(patient);

        ResponseEntity<Patient> response = patientController.addPatient(patient);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody().getName()).isEqualTo("Aman");
    }

    // ---------- 2. Get All Patients ----------
    @Test
    void testGetAllPatients() {
        Patient p = new Patient();
        p.setName("Aman");

        when(patientService.getAllPatients()).thenReturn(List.of(p));

        ResponseEntity<List<Patient>> response = patientController.getAllPatients();

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody().size()).isEqualTo(1);
    }

    // ---------- 3. Get Patient By ID ----------
    @Test
    void testGetPatientById() {
        Patient p = new Patient();
        p.setId(1L);
        p.setName("Aman");

        when(patientService.getPatientById(1L)).thenReturn(Optional.of(p));

        ResponseEntity<Patient> response = patientController.getPatientById(1L);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody().getName()).isEqualTo("Aman");
    }

    // ---------- 4. Not Found ----------
    @Test
    void testGetPatientById_NotFound() {
        when(patientService.getPatientById(1L)).thenReturn(Optional.empty());

        ResponseEntity<Patient> response = patientController.getPatientById(1L);

        assertThat(response.getStatusCodeValue()).isEqualTo(404);
    }

    // ---------- 5. Update Patient ----------
    @Test
    void testUpdatePatient() {
        Patient updated = new Patient();
        updated.setName("Updated");

        when(patientService.updatePatient(eq(1L), any(Patient.class))).thenReturn(updated);

        ResponseEntity<Patient> response = patientController.updatePatient(1L, updated);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody().getName()).isEqualTo("Updated");
    }

    // ---------- 6. Update -> Not Found ----------
    @Test
    void testUpdatePatient_NotFound() {
        when(patientService.updatePatient(eq(1L), any(Patient.class))).thenReturn(null);

        ResponseEntity<Patient> response = patientController.updatePatient(1L, new Patient());

        assertThat(response.getStatusCodeValue()).isEqualTo(404);
    }

    // ---------- 7. Delete ----------
    @Test
    void testDeletePatient() {
        doNothing().when(patientService).deletePatient(1L);

        ResponseEntity<Void> response = patientController.deletePatient(1L);

        assertThat(response.getStatusCodeValue()).isEqualTo(204);
        verify(patientService, times(1)).deletePatient(1L);
    }
}
