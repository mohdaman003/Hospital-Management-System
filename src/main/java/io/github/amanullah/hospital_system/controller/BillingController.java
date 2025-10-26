package io.github.amanullah.hospital_system.controller;

import io.github.amanullah.hospital_system.entity.Billing;
import io.github.amanullah.hospital_system.service.BillingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/billings")
@CrossOrigin("*")
public class BillingController {

    @Autowired
    private BillingService billingService;

    //Add billing
    @PostMapping
    public ResponseEntity<Billing> addBilling(@RequestBody Billing billing) {
        Billing saved = billingService.addBilling(billing);
        return ResponseEntity.ok(saved);
    }

    //Update billing
    @PutMapping("/{id}")
    public ResponseEntity<Billing> updateBilling(@PathVariable Long id, @RequestBody Billing billing) {
        Billing updated = billingService.updateBilling(id, billing);
        return ResponseEntity.ok(updated);
    }

    //Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBilling(@PathVariable Long id) {
        billingService.deleteBilling(id);
        return ResponseEntity.noContent().build();
    }

    //Get by ID
    @GetMapping("/{id}")
    public ResponseEntity<Billing> getBillingById(@PathVariable Long id) {
        return billingService.getBillingById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //Get all
    @GetMapping
    public ResponseEntity<List<Billing>> getAllBillings() {
        return ResponseEntity.ok(billingService.getAllBillings());
    }
}
