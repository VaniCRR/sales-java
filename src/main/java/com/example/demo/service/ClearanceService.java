package com.example.demo.service;

import com.example.demo.model.Clearance;
import com.example.demo.model.Sales;
import com.example.demo.repository.ClearanceRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ClearanceService {

    private final ClearanceRepository clearenceRepository;
    private final SalesService salesService;

    public Clearance createClearance(Double amount, Integer salesId) {
        Sales sales = salesService.getSalesById(salesId);
        if (sales == null) {
            throw new IllegalArgumentException("Sales with ID " + salesId + " not found.");
        }
        Clearance clearance = new Clearance(amount, salesId, sales.getId(), sales.getName());
        return clearenceRepository.save(clearance);
    }

    public List<Clearance> getAllClearances() {
        return clearenceRepository.findAll();
    }

}
