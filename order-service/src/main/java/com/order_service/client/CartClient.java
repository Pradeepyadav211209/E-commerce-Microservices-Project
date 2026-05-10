package com.order_service.client;

import com.order_service.dto.CartResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
@FeignClient(name = "cart-service", url = "http://localhost:8083")

public interface CartClient {

    @GetMapping("/api/v1/cart/{uuid}")
    CartResponse getCart(@PathVariable("uuid") String uuid);

    @DeleteMapping("/api/v1/cart/{uuid}")
    void clearCart(@PathVariable("uuid") String uuid);
}