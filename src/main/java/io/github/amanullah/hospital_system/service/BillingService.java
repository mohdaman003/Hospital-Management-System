package io.github.amanullah.hospital_system.service;

import io.github.amanullah.hospital_system.entity.Billing;
import io.github.amanullah.hospital_system.repository.BillingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BillingService {

    @Autowired
    private BillingRepository billingRepository;

    //Add billing
    public Billing addBilling(Billing billing) {
        // total calculate automatically
        double total = billing.getDoctorFee() + billing.getRoomCharge();
        billing.setTotalAmount(total);
        return billingRepository.save(billing);
    }

    //Update billing
    public Billing updateBilling(Long id, Billing billing) {
        Optional<Billing> existing = billingRepository.findById(id);
        if (existing.isPresent()) {
            Billing old = existing.get();
            old.setDoctorFee(billing.getDoctorFee());
            old.setRoomCharge(billing.getRoomCharge());
            old.setStatus(billing.getStatus());
            old.setPatient(billing.getPatient());
            old.setTotalAmount(billing.getDoctorFee() + billing.getRoomCharge());
            return billingRepository.save(old);
        } else {
            throw new RuntimeException("Billing not found with id " + id);
        }
    }

    //Delete billing
    public void deleteBilling(Long id) {
        billingRepository.deleteById(id);
    }

    //Get by ID
    public Optional<Billing> getBillingById(Long id) {
        return billingRepository.findById(id);
    }

    //Get all
    public List<Billing> getAllBillings() {
        return billingRepository.findAll();
    }
}
