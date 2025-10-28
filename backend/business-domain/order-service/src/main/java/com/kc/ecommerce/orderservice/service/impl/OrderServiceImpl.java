package com.kc.ecommerce.orderservice.service.impl;

import com.kc.ecommerce.orderservice.dto.OrderRequest;
import com.kc.ecommerce.orderservice.dto.OrderResponse;
import com.kc.ecommerce.orderservice.exception.CustomerNotFoundException;
import com.kc.ecommerce.orderservice.exception.InsufficientStockException;
import com.kc.ecommerce.orderservice.model.Order;
import com.kc.ecommerce.orderservice.model.OrderLine;
import com.kc.ecommerce.orderservice.repository.OrderRepository;
import com.kc.ecommerce.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    @Override
    @Transactional
    public OrderResponse createOrder(OrderRequest request) {
        validateCustomer(request.customerId());
        // Build order
        Order order = Order.builder()
                .customerId(request.customerId())
                .orderDate(LocalDateTime.now())
                .totalAmount(BigDecimal.ZERO)
                .build();

        BigDecimal total = BigDecimal.ZERO;
        for (OrderRequest.OrderLineItem item : request.items()) {
            validateProductStock(item.productId(), item.quantity());
            // Simulate fixed price lookup (e.g., 10.00 per item)
            BigDecimal price = BigDecimal.TEN;
            OrderLine line = OrderLine.builder()
                    .productId(item.productId())
                    .quantity(item.quantity())
                    .priceAtTimeOfOrder(price)
                    .order(order)
                    .build();
            order.getLines().add(line);
            total = total.add(price.multiply(BigDecimal.valueOf(item.quantity())));
        }
        order.setTotalAmount(total);

        Order saved = orderRepository.save(order);
        return new OrderResponse(saved.getOrderId(), saved.getCustomerId(), saved.getOrderDate(), saved.getTotalAmount());
    }

    // ---- Simulated External Validations ----
    private void validateCustomer(Long customerId) {
        if (customerId == null || customerId == 0L) {
            throw new CustomerNotFoundException("Customer not found for id=" + customerId);
        }
    }

    private void validateProductStock(Long productId, Integer quantity) {
        if (quantity != null && quantity > 5) {
            throw new InsufficientStockException("Insufficient stock for productId=" + productId + " (simulated rule: quantity > 5)");
        }
    }
}
