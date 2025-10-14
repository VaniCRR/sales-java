package com.example.demo.controller;

import com.example.demo.model.Clearance;
import com.example.demo.service.ClearanceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clearance")
public class ClearanceController {

    private final ClearanceService clearanceService;

    public ClearanceController(ClearanceService clearanceService) {
        this.clearanceService = clearanceService;
    }

    @PostMapping
    public ResponseEntity<Clearance> createClearance(@RequestParam Double amount,
                                                     @RequestParam Integer salesId) {
        Clearance clearance = clearanceService.createClearance(amount, salesId);
        return ResponseEntity.ok(clearance);
    }

    @GetMapping
    public ResponseEntity<List<Clearance>> getAllClearances() {
        return ResponseEntity.ok(clearanceService.getAllClearances());
    }

}
