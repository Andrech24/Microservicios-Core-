package com.kc.ecommerce.orderservice.service;

import com.kc.ecommerce.orderservice.dto.OrderRequest;
import com.kc.ecommerce.orderservice.dto.OrderResponse;

public interface OrderService {
    OrderResponse createOrder(OrderRequest request);
}
