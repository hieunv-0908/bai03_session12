package com.example.ex03.service;

import com.example.ex03.model.Order;
import com.example.ex03.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Order với ID: " + id));
    }

    public Order addOrder(Order order) {
        return orderRepository.save(order);
    }

    public Order updateOrder(Long id, Order orderDetails) {
        Order existingOrder = getOrderById(id); // Sẽ ném Exception nếu không thấy
        existingOrder.setCustomerName(orderDetails.getCustomerName());
        existingOrder.setProduct(orderDetails.getProduct());
        existingOrder.setQuantity(orderDetails.getQuantity());
        existingOrder.setTotalAmount(orderDetails.getTotalAmount());
        return orderRepository.save(existingOrder);
    }

    public boolean deleteOrder(Long id) {
        getOrderById(id); // Kiểm tra tồn tại, nếu không ném Exception
        return orderRepository.deleteById(id);
    }
}