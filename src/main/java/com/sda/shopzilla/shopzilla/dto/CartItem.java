package com.sda.shopzilla.shopzilla.dto;

import lombok.*;

import java.util.UUID;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
public class CartItem {
    private UUID productId;
    private String productName;
    private int quantity = 0;
    private Double price;
}
