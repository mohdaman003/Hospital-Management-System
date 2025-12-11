//package io.github.amanullah.hospital_system.controller;
//
//import jakarta.validation.Valid;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
//import io.github.amanullah.hospital_system.entity.Billing;
//import io.github.amanullah.hospital_system.service.BillingService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/billings")
//@CrossOrigin("*")
//public class BillingController {
//
//    private static final Logger logger = LoggerFactory.getLogger(PatientController.class);
//
//    @Autowired
//    private BillingService billingService;
//
//    //Add billing
//    @PostMapping
//    public ResponseEntity<Billing> addBilling( @Valid  @RequestBody Billing billing) {
//        Billing saved = billingService.addBilling(billing);
//        return ResponseEntity.ok(saved);
//    }
//
//    //Update billing
//    @PutMapping("/{id}")
//    public ResponseEntity<Billing> updateBilling( @Valid @PathVariable Long id, @RequestBody Billing billing) {
//        Billing updated = billingService.updateBilling(id, billing);
//        return ResponseEntity.ok(updated);
//    }
//
//    //Delete
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteBilling(@PathVariable Long id) {
//        billingService.deleteBilling(id);
//        return ResponseEntity.noContent().build();
//    }
//
//    //Get by ID
//    @GetMapping("/{id}")
//    public ResponseEntity<Billing> getBillingById(@PathVariable Long id) {
//        return billingService.getBillingById(id)
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }
//
//    //Get all
//    @GetMapping
//    public ResponseEntity<List<Billing>> getAllBillings() {
//        return ResponseEntity.ok(billingService.getAllBillings());
//    }
//}
package io.github.amanullah.hospitalsystem.controller;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import io.github.amanullah.hospitalsystem.entity.Billing;
import io.github.amanullah.hospitalsystem.service.BillingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;

import java.util.List;

@RestController
@RequestMapping("/api/billings")
@CrossOrigin("*")
public class BillingController {

    private static final Logger logger = LoggerFactory.getLogger(BillingController.class);

    @Autowired
    private BillingService billingService;

    @Operation(summary = "Add new billing", description = "Creates a new billing record for a patient")
    @PostMapping
    public ResponseEntity<Billing> addBilling(@Valid @RequestBody Billing billing) {
        Billing saved = billingService.addBilling(billing);
        return ResponseEntity.ok(saved);
    }

    @Operation(summary = "Update billing", description = "Updates an existing billing record by ID")
    @PutMapping("/{id}")
    public ResponseEntity<Billing> updateBilling(@Valid @PathVariable Long id, @RequestBody Billing billing) {
        Billing updated = billingService.updateBilling(id, billing);
        return ResponseEntity.ok(updated);
    }

    @Operation(summary = "Delete billing", description = "Deletes a billing record by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBilling(@PathVariable Long id) {
        billingService.deleteBilling(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Get billing by ID", description = "Fetches a single billing record by ID")
    @GetMapping("/{id}")
    public ResponseEntity<Billing> getBillingById(@PathVariable Long id) {
        return billingService.getBillingById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Get all billings", description = "Returns a list of all billing records")
    @GetMapping
    public ResponseEntity<List<Billing>> getAllBillings() {
        return ResponseEntity.ok(billingService.getAllBillings());
    }
}
