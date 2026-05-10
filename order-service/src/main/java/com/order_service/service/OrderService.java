package com.order_service.service;

import com.order_service.client.CartClient;
import com.order_service.dto.CartResponse;
import com.order_service.entity.Order;
import com.order_service.entity.OrderItem;
import com.order_service.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartClient cartClient;

    public OrderService(OrderRepository orderRepository, CartClient cartClient) {
        this.orderRepository = orderRepository;
        this.cartClient = cartClient;
    }

    public Order placeOrder(String uuid) {

        // ✅ 1. Validate UUID
        if (uuid == null || uuid.isEmpty()) {
            throw new RuntimeException("Cart UUID is missing");
        }

        // ✅ 2. Fetch Cart
        CartResponse cart;
        try {
            cart = cartClient.getCart(uuid);
        } catch (Exception e) {
            throw new RuntimeException("Cart service unavailable or invalid UUID");
        }

        // ✅ 3. Validate Cart
        if (cart == null || cart.getItems() == null || cart.getItems().isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        // ✅ 4. Create Order
        Order order = new Order();
        order.setCartUuid(uuid);
        order.setStatus("CREATED");
        order.setPaymentStatus("PENDING");

        BigDecimal total = BigDecimal.ZERO;

        // ✅ 5. Convert CartItems → OrderItems
        for (CartResponse.CartItemDto cartItem : cart.getItems()) {

            if (cartItem.getQuantity() == null || cartItem.getQuantity() <= 0 || cartItem.getPrice() == null) {
                continue;
            }

            OrderItem item = new OrderItem();
            item.setProductId(cartItem.getProductId());
            item.setBrandId(cartItem.getBrandId());
            item.setQuantity(cartItem.getQuantity());
            item.setPrice(cartItem.getPrice());
            item.setOrder(order);

            order.getItems().add(item);

            BigDecimal itemTotal = cartItem.getPrice()
                    .multiply(BigDecimal.valueOf(cartItem.getQuantity()));

            total = total.add(itemTotal);
        }

        // ✅ 6. Final validation
        if (order.getItems().isEmpty()) {
            throw new RuntimeException("No valid items in cart");
        }

        order.setTotalAmount(total);

        // ✅ 7. Save Order
        Order savedOrder = orderRepository.save(order);

        // ✅ 8. Clear Cart (IMPORTANT)
        cartClient.clearCart(uuid);

        return savedOrder;
    }

    public void updateOrderStatus(Long orderId, String status) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with ID: " + orderId));

        order.setStatus(status);

        // ✅ FIX: update payment status
        if ("PAID".equals(status)) {
            order.setPaymentStatus("SUCCESS");
        }

        orderRepository.save(order);
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }
}