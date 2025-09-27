package com.infosys.Customer;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final UserServiceClient userServiceClient;
    private final OrderServiceClient orderServiceClient;

    // ✅ Constructor injection (recommended)
    public CustomerController(UserServiceClient userServiceClient, OrderServiceClient orderServiceClient) {
        this.userServiceClient = userServiceClient;
        this.orderServiceClient = orderServiceClient;
    }

    @GetMapping("/user/{id}/details")
    public UserOrderResponse getUserDetailsWithOrders(@PathVariable("id") Long id) {
        User user = userServiceClient.getUserById(id);
        List<Order> orders = orderServiceClient.getOrdersByUserId(id);

        return UserOrderResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .orders(orders)
                .build();
    }
}
