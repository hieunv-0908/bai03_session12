package com.example.ex03.repository;

import com.example.ex03.model.Order;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class OrderRepository {
    private final List<Order> orders = new ArrayList<>();
    private Long nextId = 1L;

    public List<Order> findAll() { return orders; }

    public Optional<Order> findById(Long id) {
        return orders.stream().filter(o -> o.getId().equals(id)).findFirst();
    }

    public Order save(Order order) {
        if (order.getId() == null) {
            order.setId(nextId++);
            orders.add(order);
        } else {
            orders.removeIf(o -> o.getId().equals(order.getId()));
            orders.add(order);
        }
        return order;
    }

    public boolean deleteById(Long id) {
        return orders.removeIf(o -> o.getId().equals(id));
    }
}