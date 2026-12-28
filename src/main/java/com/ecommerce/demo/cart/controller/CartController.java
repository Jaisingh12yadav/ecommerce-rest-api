
package com.ecommerce.demo.cart.controller;

import com.ecommerce.demo.cart.dto.CartDtos.*;
import com.ecommerce.demo.cart.service.CartService;

import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/items")
    public CartResponse addItem(
            Authentication authentication,
            @Valid @RequestBody AddItemRequest request) {
        return cartService.addItem(
                authentication.getName(), request);
    }

    @GetMapping
    public CartResponse getCart(Authentication authentication) {
        return cartService.getCart(authentication.getName());
    }

    @PutMapping("/items/{productId}")
    public CartResponse updateQuantity(
            Authentication authentication,
            @PathVariable Long productId,
            @Valid @RequestBody UpdateQuantityRequest request) {
        return cartService.updateQuantity(
                authentication.getName(), productId, request);
    }

    @DeleteMapping("/items/{productId}")
    public CartResponse removeItem(
            Authentication authentication,
            @PathVariable Long productId) {
        return cartService.removeItem(
                authentication.getName(), productId);
    }

    @DeleteMapping
    public CartResponse clearCart(Authentication authentication) {
        return cartService.clearCart(authentication.getName());
    }
}
