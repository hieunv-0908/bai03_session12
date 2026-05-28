package com.example.ex03.service;

import com.example.ex03.model.Order;
import com.example.ex03.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private com.example.ex03.service.OrderService orderService;

    @Test
    void getAllOrders_ReturnNonEmptyList() {
        // Arrange
        Order order = new Order(1L, "Alice", "Laptop", 1, 1500.0);
        when(orderRepository.findAll()).thenReturn(Arrays.asList(order));

        // Act
        List<Order> result = orderService.getAllOrders();

        // Assert
        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
        verify(orderRepository, times(1)).findAll();
    }

    @Test
    void getOrderById_Found() {
        // Arrange
        Order order = new Order(1L, "Alice", "Laptop", 1, 1500.0);
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));

        // Act
        Order result = orderService.getOrderById(1L);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void getOrderById_NotFound_ThrowException() {
        // Arrange
        when(orderRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> {
            orderService.getOrderById(99L);
        });
        assertTrue(exception.getMessage().contains("Không tìm thấy Order"));
    }

    @Test
    void addOrder_Success() {
        // Arrange
        Order newOrder = new Order(null, "Bob", "Phone", 2, 800.0);
        Order savedOrder = new Order(1L, "Bob", "Phone", 2, 800.0);
        when(orderRepository.save(newOrder)).thenReturn(savedOrder);

        // Act
        Order result = orderService.addOrder(newOrder);

        // Assert
        assertNotNull(result.getId());
        assertEquals(1L, result.getId());
        assertEquals("Bob", result.getCustomerName());
    }

    @Test
    void updateOrder_Success() {
        // Arrange
        Order existingOrder = new Order(1L, "Bob", "Phone", 2, 800.0);
        Order updateDetails = new Order(null, "Bob Updated", "Tablet", 1, 500.0);

        when(orderRepository.findById(1L)).thenReturn(Optional.of(existingOrder));
        when(orderRepository.save(any(Order.class))).thenReturn(existingOrder); // existingOrder đã được set data mới

        // Act
        Order result = orderService.updateOrder(1L, updateDetails);

        // Assert
        assertEquals("Bob Updated", result.getCustomerName());
        assertEquals("Tablet", result.getProduct());
        verify(orderRepository, times(1)).save(existingOrder);
    }

    @Test
    void deleteOrder_RemovesElement() {
        // Arrange
        Order existingOrder = new Order(1L, "Bob", "Phone", 2, 800.0);
        when(orderRepository.findById(1L)).thenReturn(Optional.of(existingOrder));
        when(orderRepository.deleteById(1L)).thenReturn(true);

        // Act
        boolean result = orderService.deleteOrder(1L);

        // Assert
        assertTrue(result);
        verify(orderRepository, times(1)).deleteById(1L);
    }
}