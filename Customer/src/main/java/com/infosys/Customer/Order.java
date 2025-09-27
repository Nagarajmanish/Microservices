package com.infosys.Customer;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Order {
    private Long orderId;
    private Long userId;
    private String product;
    private double price;
}
