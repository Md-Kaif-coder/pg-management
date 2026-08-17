package com.pgmanagement.service;

import com.pgmanagement.dto.ComplaintRequest;
import com.pgmanagement.entity.Complaint;
import com.pgmanagement.entity.Tenant;
import com.pgmanagement.exception.ResourceNotFoundException;
import com.pgmanagement.repository.ComplaintRepository;
import com.pgmanagement.repository.TenantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComplaintService {

    private final ComplaintRepository complaintRepository;
    private final TenantRepository tenantRepository;

    public ComplaintService(
            ComplaintRepository complaintRepository,
            TenantRepository tenantRepository) {
        this.complaintRepository = complaintRepository;
        this.tenantRepository = tenantRepository;
    }

    public Complaint createComplaint(ComplaintRequest request) {

        Tenant tenant = tenantRepository.findById(request.tenantId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Complaint not found with id: " + request.tenantId()));

        Complaint complaint = new Complaint();

        complaint.setTitle(request.title());
        complaint.setDescription(request.description());
        complaint.setStatus(request.status());
        complaint.setPriority(request.priority());
        complaint.setCreatedDate(request.createdDate());
        complaint.setTenant(tenant);

        return complaintRepository.save(complaint);
    }

    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }

    public Complaint updateComplaint(Long id, ComplaintRequest request) {

        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Complaint not found"));

        Tenant tenant = tenantRepository.findById(request.tenantId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Complaint not found with id: " + id));

        complaint.setTitle(request.title());
        complaint.setDescription(request.description());
        complaint.setStatus(request.status());
        complaint.setPriority(request.priority());
        complaint.setCreatedDate(request.createdDate());
        complaint.setTenant(tenant);

        return complaintRepository.save(complaint);
    }

    public void deleteComplaint(Long id) {

        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Complaint not found with id: " + id));

        complaintRepository.delete(complaint);
    }
}