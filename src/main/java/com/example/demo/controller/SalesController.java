package com.example.demo.controller;

import com.example.demo.model.Sales;
import com.example.demo.service.SalesService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sales")
public class SalesController {

    private final SalesService salesService;

    public SalesController(SalesService salesService) {
        this.salesService = salesService;
    }

    @GetMapping
    public List<Sales> getAllSales() {
        return salesService.getAllSales();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sales> getById(@PathVariable Integer id) {
        Sales sales = salesService.getSalesById(id);
        return sales != null ? ResponseEntity.ok(sales) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public Sales create(@RequestBody Sales sales) {
        return salesService.create(sales);
    }

    @PutMapping("/{id}")
    public Sales update(@PathVariable Integer id, @RequestBody Sales sales) {
        sales.setId(id);
        return salesService.update(sales);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        salesService.delete(id);
    }

    @GetMapping("/max")
    public Sales getMaxAmount() {
        return salesService.getMaxAmount();
    }

    @GetMapping("/top5")
    public List<Sales> getTop5Sales() {
        return salesService.getTop5Sales();
    }

    @GetMapping("/ordered")
    public List<Sales> getOrderedSales() {
        return salesService.getOrderedSales();
    }

    @GetMapping("/average")
    public Double getAverageAmount() {
        return salesService.getAverageAmount();
    }
}
