
package com.ecommerce.demo.order.service;

import com.ecommerce.demo.order.entity.Order;
import com.ecommerce.demo.order.entity.OrderItem;
import com.ecommerce.demo.order.entity.OrderStatus;
import com.ecommerce.demo.order.repository.OrderRepository;
import com.ecommerce.demo.order.repository.OrderItemRepository;

import com.ecommerce.demo.cart.entity.CartItem;
import com.ecommerce.demo.cart.repository.CartItemRepository;

import com.ecommerce.demo.user.entity.User;
import com.ecommerce.demo.user.repository.UserRepository;

import com.ecommerce.demo.entity.Product;
import com.ecommerce.demo.repository.ProductRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public OrderService(
            OrderRepository orderRepository,
            OrderItemRepository orderItemRepository,
            CartItemRepository cartItemRepository,
            UserRepository userRepository,
            ProductRepository productRepository) {

        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.cartItemRepository = cartItemRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public Order placeOrder(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<CartItem> cartItems =
                cartItemRepository.findByUser_Id(user.getId());

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.PLACED);

        double totalAmount = 0;

        List<OrderItem> orderItems = new ArrayList<>();

        for (CartItem cartItem : cartItems) {

            Product product = productRepository.findById(
                    cartItem.getProduct().getId()
            ).orElseThrow(() ->
                    new RuntimeException("Product not found"));

            int quantity = cartItem.getQuantity();

            if (product.getQuantity() < quantity) {
                throw new RuntimeException(
                        "Insufficient stock for " + product.getName());
            }

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(quantity);
            item.setPrice(product.getPrice());

            orderItems.add(item);

            totalAmount += product.getPrice() * quantity;

            product.setQuantity(product.getQuantity() - quantity);
            productRepository.save(product);
        }

        order.setTotalAmount(totalAmount);

        Order savedOrder = orderRepository.save(order);

        orderItemRepository.saveAll(orderItems);

        cartItemRepository.deleteByUser_Id(user.getId());

        return savedOrder;
    }

    @Transactional(readOnly = true)
    public List<Order> getMyOrders(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return orderRepository.findByUser_Id(user.getId());
    }

    @Transactional(readOnly = true)
    public Order getOrderDetails(Long orderId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return orderRepository.findByIdAndUser_Id(
                orderId, user.getId()
        ).orElseThrow(() -> new RuntimeException("Order not found"));
    }

    @Transactional
    public Order cancelOrder(Long orderId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Order order = orderRepository.findByIdAndUser_Id(
                orderId, user.getId()
        ).orElseThrow(() -> new RuntimeException("Order not found"));

        if (order.getStatus() != OrderStatus.PLACED
                && order.getStatus() != OrderStatus.CONFIRMED) {
            throw new RuntimeException("Order cannot be cancelled");
        }

        List<OrderItem> items =
                orderItemRepository.findByOrder_Id(orderId);

        for (OrderItem item : items) {

            Product product = item.getProduct();

            product.setQuantity(
                    product.getQuantity() + item.getQuantity()
            );

            productRepository.save(product);
        }

        order.setStatus(OrderStatus.CANCELLED);

        return orderRepository.save(order);
    }
}
