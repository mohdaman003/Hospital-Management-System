package io.github.amanullah.hospitalsystem.controller;

import io.github.amanullah.hospitalsystem.entity.Billing;
import io.github.amanullah.hospitalsystem.service.BillingService;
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

public class BillingControllerTest {

    @Mock
    private BillingService billingService;

    @InjectMocks
    private BillingController billingController;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    // ---------- 1. Add Billing ----------
    @Test
    void testAddBilling() {
        Billing billing = new Billing();
        billing.setTotalAmount(5000.0);

        when(billingService.addBilling(any(Billing.class))).thenReturn(billing);

        ResponseEntity<Billing> response = billingController.addBilling(billing);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody().getTotalAmount()).isEqualTo(5000.0);
    }

    // ---------- 2. Get All Billings ----------
    @Test
    void testGetAllBillings() {
        Billing b = new Billing();
        b.setTotalAmount(5000.0);

        when(billingService.getAllBillings()).thenReturn(List.of(b));

        ResponseEntity<List<Billing>> response = billingController.getAllBillings();

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody().size()).isEqualTo(1);
    }

    // ---------- 3. Get Billing By ID ----------
    @Test
    void testGetBillingById() {
        Billing b = new Billing();
        b.setId(1L);
        b.setTotalAmount(5000.0);

        when(billingService.getBillingById(1L)).thenReturn(Optional.of(b));

        ResponseEntity<Billing> response = billingController.getBillingById(1L);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody().getTotalAmount()).isEqualTo(5000.0);
    }

    // ---------- 4. Get Billing By ID -> Not Found ----------
    @Test
    void testGetBillingById_NotFound() {
        when(billingService.getBillingById(1L)).thenReturn(Optional.empty());

        ResponseEntity<Billing> response = billingController.getBillingById(1L);

        assertThat(response.getStatusCodeValue()).isEqualTo(404);
    }

    // ---------- 5. Update Billing ----------
    @Test
    void testUpdateBilling() {
        Billing updated = new Billing();
        updated.setTotalAmount(8000.0);

        when(billingService.updateBilling(eq(1L), any(Billing.class))).thenReturn(updated);

        ResponseEntity<Billing> response = billingController.updateBilling(1L, updated);

        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody().getTotalAmount()).isEqualTo(8000.0);
    }

    // ---------- 6. Update -> Not Found ----------
//    @Test
//    void testUpdateBilling_NotFound() {
//        when(billingService.updateBilling(eq(1L), any(Billing.class))).thenReturn(null);
//
//        ResponseEntity<Billing> response = billingController.updateBilling(1L, new Billing());
//
//        assertThat(response.getStatusCodeValue()).isEqualTo(404);
//    }

    // ---------- 7. Delete Billing ----------
    @Test
    void testDeleteBilling() {
        doNothing().when(billingService).deleteBilling(1L);

        ResponseEntity<Void> response = billingController.deleteBilling(1L);

        assertThat(response.getStatusCodeValue()).isEqualTo(204);
        verify(billingService, times(1)).deleteBilling(1L);
    }
}
