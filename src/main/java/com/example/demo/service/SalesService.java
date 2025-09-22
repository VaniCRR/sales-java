package com.example.demo.service;

import com.example.demo.model.Sales;
import com.example.demo.repository.InMemorySalesRespository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SalesService {

    private final InMemorySalesRespository respository;

    public SalesService(InMemorySalesRespository respository) {
        this.respository = respository;
    }

    public List<Sales> getAllSales() {
        return respository.findAll();
    }

    public Sales getSalesById(Integer id) {
        return respository.findById(id);
    }

    public Sales create(Sales sales) {
        return respository.save(sales);
    }

    public Sales update(Sales sales) {
        return respository.save(sales);
    }

    public void delete(Integer id) {
        respository.deleteById(id);
    }

    public Sales getMaxAmount() {
        return respository.findAll()
                .stream()
                .max(Comparator.comparing(Sales::getAmount))
                .orElse(null);
    }

    public List<Sales> getTop5Sales() {
        return respository.findAll()
                .stream()
                .sorted(Comparator.comparing(Sales::getAmount).reversed())
                .limit(5)
                .collect(Collectors.toList());
    }

    public List<Sales> getOrderedSales() {
        return respository.findAll()
                .stream()
                .sorted(Comparator.comparing(Sales::getAmount).reversed())
                .collect(Collectors.toList());
    }

    public Double getAverageAmount() {
        return respository.findAll()
                .stream()
                .mapToDouble(Sales::getAmount)
                .average()
                .orElse(0.0);
    }

}
