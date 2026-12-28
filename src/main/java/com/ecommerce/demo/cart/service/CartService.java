
package com.ecommerce.demo.cart.service;

import com.ecommerce.demo.cart.dto.CartDtos.*;
import com.ecommerce.demo.cart.entity.CartItem;
import com.ecommerce.demo.cart.repository.CartItemRepository;
import com.ecommerce.demo.entity.Product;
import com.ecommerce.demo.repository.ProductRepository;
import com.ecommerce.demo.user.entity.User;
import com.ecommerce.demo.user.repository.UserRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional
public class CartService {

    private final CartItemRepository cartRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public CartService(
            CartItemRepository cartRepository,
            ProductRepository productRepository,
            UserRepository userRepository) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    private User getUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "User not found"));
    }

    private CartItem getItem(Long userId, Long productId) {
        return cartRepository
                .findByUser_IdAndProduct_Id(userId, productId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Cart item not found"));
    }

    private void checkStock(Product product, long quantity) {
        if (quantity > product.getQuantity()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Insufficient stock");
        }
    }

    public CartResponse addItem(String email, AddItemRequest request) {
        User user = getUser(email);

        Product product = productRepository
                .findById(request.productId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Product not found"));

        CartItem item = cartRepository
                .findByUser_IdAndProduct_Id(
                        user.getId(), product.getId())
                .orElseGet(CartItem::new);

        long quantity = item.getQuantity() + (long) request.quantity();
        checkStock(product, quantity);

        item.setUser(user);
        item.setProduct(product);
        item.setQuantity((int) quantity);
        cartRepository.save(item);

        return getCart(email);
    }

    @Transactional(readOnly = true)
    public CartResponse getCart(String email) {
        User user = getUser(email);

        List<ItemResponse> items = cartRepository
                .findByUser_Id(user.getId())
                .stream()
                .map(item -> {
                    Product product = item.getProduct();
                    BigDecimal price =
                            BigDecimal.valueOf(product.getPrice());
                    BigDecimal subtotal = price.multiply(
                            BigDecimal.valueOf(item.getQuantity()));

                    return new ItemResponse(
                            product.getId(),
                            product.getName(),
                            price,
                            item.getQuantity(),
                            subtotal
                    );
                })
                .toList();

        BigDecimal total = items.stream()
                .map(ItemResponse::subtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new CartResponse(items, total);
    }

    public CartResponse updateQuantity(
            String email, Long productId,
            UpdateQuantityRequest request) {

        User user = getUser(email);
        CartItem item = getItem(user.getId(), productId);

        checkStock(item.getProduct(), request.quantity());
        item.setQuantity(request.quantity());
        cartRepository.save(item);

        return getCart(email);
    }

    public CartResponse removeItem(String email, Long productId) {
        User user = getUser(email);
        CartItem item = getItem(user.getId(), productId);
        cartRepository.delete(item);

        return getCart(email);
    }

    public CartResponse clearCart(String email) {
        User user = getUser(email);
        cartRepository.deleteByUser_Id(user.getId());

        return getCart(email);
    }
}
