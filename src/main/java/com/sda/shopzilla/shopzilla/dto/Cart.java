package com.sda.shopzilla.shopzilla.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Getter @Setter
public class Cart {
    protected List<CartItem> items = new ArrayList<>();
    protected Double total = 0d;

    public int size() {
        return items.size();
    }

    public List<CartItem> items() {
        return new ArrayList<>(items);
    }

    public void addProduct(UUID id, String name, Double price, String image, AddItemRequest request) {
        Optional<CartItem> item = items.stream().filter(o -> id != null && id.equals(o.getProductId())).findFirst();
        if (item.isPresent()) {
            items.forEach(o -> {
                if (id.equals(o.getProductId())) {
                    o.setQuantity(request.isClear() ? request.getQuantity(): o.getQuantity() + request.getQuantity());
                }
            });
        }
        else {
            CartItem newItem = CartItem.builder()
                    .productId(id)
                    .productName(name)
                    .quantity(request.getQuantity())
                    .productImage(image)
                    .price(price)
                    .build();
            items.add(newItem);
        }

        updateTotal();
    }

    public void removeProduct(UUID id) {
        items.removeIf(o -> id != null && id.equals(o.getProductId()));
        updateTotal();
    }

    private void updateTotal() {
        total = items.stream().mapToDouble(o -> o.getPrice() * o.getQuantity()).sum();
    }
}
