package com.infosys.Customer;


import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserOrderResponse {

    private Long id;
    private String name;
    List<Order> orders;

    public UserOrderResponse(User user, List<Order> orders) {
        this.id = user.getId();
        this.name = user.getName();
        this.orders = orders;
    }
}
