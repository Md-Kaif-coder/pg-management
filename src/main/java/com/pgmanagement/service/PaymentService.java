package com.pgmanagement.service;

import com.pgmanagement.dto.PaymentRequest;
import com.pgmanagement.entity.Payment;
import com.pgmanagement.entity.Tenant;
import com.pgmanagement.exception.ResourceNotFoundException;
import com.pgmanagement.repository.PaymentRepository;
import com.pgmanagement.repository.TenantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final TenantRepository tenantRepository;

    public PaymentService(
            PaymentRepository paymentRepository,
            TenantRepository tenantRepository) {

        this.paymentRepository = paymentRepository;
        this.tenantRepository = tenantRepository;
    }

    // =========================
    // CREATE PAYMENT
    // =========================
    public Payment createPayment(PaymentRequest request) {

        Tenant tenant = tenantRepository.findById(request.tenantId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Tenant not found with id: "
                                        + request.tenantId()));

        Payment payment = new Payment();

        payment.setAmount(request.amount());
        payment.setPaymentDate(request.paymentDate());
        payment.setPaymentMethod(request.paymentMethod());
        payment.setStatus(request.status());
        payment.setMonth(request.month());
        payment.setTenant(tenant);

        return paymentRepository.save(payment);
    }

    // =========================
    // GET ALL PAYMENTS
    // =========================
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    // =========================
    // UPDATE PAYMENT
    // =========================
    public Payment updatePayment(
            Long id,
            PaymentRequest request) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Payment not found with id: " + id));

        Tenant tenant = tenantRepository.findById(request.tenantId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Tenant not found with id: "
                                        + request.tenantId()));

        payment.setAmount(request.amount());
        payment.setPaymentDate(request.paymentDate());
        payment.setPaymentMethod(request.paymentMethod());
        payment.setStatus(request.status());
        payment.setMonth(request.month());
        payment.setTenant(tenant);

        return paymentRepository.save(payment);
    }

    // =========================
    // DELETE PAYMENT
    // =========================
    public void deletePayment(Long id) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Payment not found with id: " + id));

        paymentRepository.delete(payment);
    }
}