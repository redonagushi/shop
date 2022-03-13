package com.sda.shopzilla.shopzilla.controller;

import com.sda.shopzilla.shopzilla.dto.AddItemRequest;
import com.sda.shopzilla.shopzilla.dto.Cart;
import com.sda.shopzilla.shopzilla.service.cart.CartService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

@Controller
@SessionAttributes(value = {"cart", "filter"})
public class CartController extends BaseController {
    protected final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/cart")
    public String index(@ModelAttribute("cart") Cart cart) {
        return "cart";
    }

    @PostMapping("/cart/add")
    public String update(AddItemRequest request, @ModelAttribute("cart") Cart cart) {
        cartService.addToCart(request, cart);
        return String.format("redirect:%s", request.getReturnUrl());
    }

    @PostMapping("/cart/delete")
    public String delete(AddItemRequest request, @ModelAttribute("cart") Cart cart) {
        cartService.removeFromCart(request, cart);
        return String.format("redirect:%s", request.getReturnUrl());
    }
}


