package com.pgmanagement.controller;

import com.pgmanagement.repository.BedRepository;
import com.pgmanagement.repository.PaymentRepository;
import com.pgmanagement.repository.PropertyRepository;
import com.pgmanagement.repository.TenantRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final PropertyRepository propertyRepository;
    private final TenantRepository tenantRepository;
    private final BedRepository bedRepository;
    private final PaymentRepository paymentRepository;

    public DashboardController(
            PropertyRepository propertyRepository,
            TenantRepository tenantRepository,
            BedRepository bedRepository,
            PaymentRepository paymentRepository) {

        this.propertyRepository = propertyRepository;
        this.tenantRepository = tenantRepository;
        this.bedRepository = bedRepository;
        this.paymentRepository = paymentRepository;
    }

    @GetMapping("/summary")
    public Map<String, Object> getSummary() {

        Map<String, Object> summary = new HashMap<>();

        summary.put("totalProperties", propertyRepository.count());
        summary.put("totalTenants", tenantRepository.count());
        summary.put("totalBeds", bedRepository.count());

        long availableBeds = bedRepository.findAll()
                .stream()
                .filter(b -> "AVAILABLE".equalsIgnoreCase(b.getStatus()))
                .count();

        long occupiedBeds = bedRepository.findAll()
                .stream()
                .filter(b -> "OCCUPIED".equalsIgnoreCase(b.getStatus()))
                .count();

        long paidPayments = paymentRepository.findAll()
                .stream()
                .filter(p -> "PAID".equalsIgnoreCase(p.getStatus()))
                .count();

        long pendingPayments = paymentRepository.findAll()
                .stream()
                .filter(p -> "PENDING".equalsIgnoreCase(p.getStatus()))
                .count();

        summary.put("availableBeds", availableBeds);
        summary.put("occupiedBeds", occupiedBeds);
        summary.put("paidPayments", paidPayments);
        summary.put("pendingPayments", pendingPayments);

        return summary;
    }
}