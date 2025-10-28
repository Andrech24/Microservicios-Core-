package com.kc.ecommerce.orderservice.dto;

import jakarta.validation.constraints.*;
import java.util.List;

public record OrderRequest(
        @NotNull Long customerId,
        @NotEmpty List<OrderLineItem> items
) {
    public record OrderLineItem(
            @NotNull Long productId,
            @NotNull @Min(1) Integer quantity
    ) {}
}
