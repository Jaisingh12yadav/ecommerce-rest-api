
package com.ecommerce.demo.cart.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.util.List;

public class CartDtos {

    public record AddItemRequest(
            @NotNull @Positive Long productId,
            @NotNull @Positive Integer quantity
    ) {}

    public record UpdateQuantityRequest(
            @NotNull @Positive Integer quantity
    ) {}

    public record ItemResponse(
            Long productId,
            String productName,
            BigDecimal price,
            int quantity,
            BigDecimal subtotal
    ) {}

    public record CartResponse(
            List<ItemResponse> items,
            BigDecimal total
    ) {}
}
