package io.github.amanullah.hospitalsystem.controller;

import io.github.amanullah.hospitalsystem.entity.Appointment;
import io.github.amanullah.hospitalsystem.service.AppointmentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class AppointmentControllerTest {

    @Mock
    private AppointmentService appointmentService;

    @InjectMocks
    private AppointmentController appointmentController;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    // ----------------- Add Appointment -----------------
    @Test
    void testAddAppointment() {
        Appointment appt = new Appointment();
        appt.setId(1L);


        when(appointmentService.addAppointment(any(Appointment.class))).thenReturn(appt);

        ResponseEntity<Appointment> response = appointmentController.addAppointment(appt);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        //assertThat(response.getBody().getPatientName()).isEqualTo("Aman");
    }

    // ----------------- Update Appointment -----------------
    @Test
    void testUpdateAppointment() {
        Appointment appt = new Appointment();
        appt.setId(1L);
       // appt.setPatientName("Updated");

        when(appointmentService.updateAppointment(eq(1L), any(Appointment.class))).thenReturn(appt);

        ResponseEntity<Appointment> response =
                appointmentController.updateAppointment(1L, appt);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
       // assertThat(response.getBody().getPatientName()).isEqualTo("Updated");
    }

    // ----------------- Delete Appointment -----------------
    @Test
    void testDeleteAppointment() {
        doNothing().when(appointmentService).deleteAppointment(1L);

        ResponseEntity<Void> response = appointmentController.deleteAppointment(1L);

        assertThat(response.getStatusCodeValue()).isEqualTo(204);
        verify(appointmentService, times(1)).deleteAppointment(1L);
    }

    // ----------------- Get Appointment by ID -----------------
    @Test
    void testGetAppointmentById_Found() {
        Appointment appt = new Appointment();
        appt.setId(1L);

        when(appointmentService.getAppointmentById(1L)).thenReturn(Optional.of(appt));

        ResponseEntity<Appointment> response =
                appointmentController.getAppointmentById(1L);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody().getId()).isEqualTo(1L);
    }

    @Test
    void testGetAppointmentById_NotFound() {
        when(appointmentService.getAppointmentById(1L)).thenReturn(Optional.empty());

        ResponseEntity<Appointment> response =
                appointmentController.getAppointmentById(1L);

        assertThat(response.getStatusCodeValue()).isEqualTo(404);
    }

    // ----------------- Get All Appointments -----------------
    @Test
    void testGetAllAppointments() {
        Appointment a1 = new Appointment();
        Appointment a2 = new Appointment();

        when(appointmentService.getAllAppointments())
                .thenReturn(Arrays.asList(a1, a2));

        ResponseEntity<List<Appointment>> response =
                appointmentController.getAllAppointments();

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody().size()).isEqualTo(2);
    }
}
