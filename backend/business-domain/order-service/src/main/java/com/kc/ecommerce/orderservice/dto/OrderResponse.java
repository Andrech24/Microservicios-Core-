package com.kc.ecommerce.orderservice.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record OrderResponse(
        Long orderId,
        Long customerId,
        LocalDateTime orderDate,
        BigDecimal totalAmount
) {}
