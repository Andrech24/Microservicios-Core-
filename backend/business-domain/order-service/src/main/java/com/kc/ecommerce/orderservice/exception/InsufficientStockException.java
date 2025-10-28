package com.kc.ecommerce.orderservice.exception;

import com.kc.ecommerce.orderservice.common.exception.BusinessException;

public class InsufficientStockException extends BusinessException {
    public InsufficientStockException(String message) { super(message); }
}
