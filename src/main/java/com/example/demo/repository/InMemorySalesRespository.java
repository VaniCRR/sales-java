package com.example.demo.repository;

import com.example.demo.model.Sales;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemorySalesRespository {

    private final Map<Integer, Sales> cache = new ConcurrentHashMap<>();

    public InMemorySalesRespository() {
        cache.put(1, new Sales(1, "CABA", 1200.0));
        cache.put(2, new Sales(2, "GBA_1", 800.0));
        cache.put(3, new Sales(3, "GBA_2", 500.0));
        cache.put(4, new Sales(4, "Santa Fe", 700.0));
        cache.put(5, new Sales(5, "Córdoba", 950.0));
        cache.put(6, new Sales(6, "Misiones", 200.0));
        cache.put(7, new Sales(7, "Salta", 400.0));
        cache.put(8, new Sales(8, "Chubut", 300.0));
        cache.put(9, new Sales(9, "Santa Cruz", 100.0));
        cache.put(10, new Sales(10, "Catamarca", 50.0));
    }

    public List<Sales> findAll() {
        return new ArrayList<>(cache.values());
    }

    public Sales findById(Integer id) {
        return cache.get(id);
    }

    public Sales save(Sales sales) {
        cache.put(sales.getId(), sales);
        return sales;
    }

    public void deleteById(Integer id) {
        cache.remove(id);
    }
}
