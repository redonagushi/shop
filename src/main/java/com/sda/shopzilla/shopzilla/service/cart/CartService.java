package com.sda.shopzilla.shopzilla.service.cart;

import com.sda.shopzilla.shopzilla.dto.AddItemRequest;
import com.sda.shopzilla.shopzilla.dto.Cart;

public interface CartService {
    public boolean addToCart(AddItemRequest request, Cart cart);
    public boolean removeFromCart(AddItemRequest request, Cart cart);
}
