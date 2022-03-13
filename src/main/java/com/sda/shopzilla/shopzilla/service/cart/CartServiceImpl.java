package com.sda.shopzilla.shopzilla.service.cart;

import com.sda.shopzilla.shopzilla.dto.AddItemRequest;
import com.sda.shopzilla.shopzilla.dto.Cart;
import com.sda.shopzilla.shopzilla.repositories.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class CartServiceImpl implements CartService{
    protected final ProductRepository productRepository;

    public CartServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public boolean addToCart(AddItemRequest request, Cart cart) {
        if (request == null || request.getId() == null) return false;
        return productRepository.findById(request.getId())
                .map(o -> {
                    cart.addProduct(o.getId(), o.getName(), o.getPrice(), o.getImage(), request);
                    return true;
                })
                .orElse(false);
    }

    @Override
    public boolean removeFromCart(AddItemRequest request, Cart cart) {
        if (request == null || request.getId() == null) return false;
        return productRepository.findById(request.getId())
                .map(o -> {
                    cart.removeProduct(o.getId());
                    return true;
                })
                .orElse(false);
    }
}
