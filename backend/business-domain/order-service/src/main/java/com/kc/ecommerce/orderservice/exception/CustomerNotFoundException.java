package com.kc.ecommerce.orderservice.exception;

import com.kc.ecommerce.orderservice.common.exception.BusinessException;

public class CustomerNotFoundException extends BusinessException {
    public CustomerNotFoundException(String message) { super(message); }
}
