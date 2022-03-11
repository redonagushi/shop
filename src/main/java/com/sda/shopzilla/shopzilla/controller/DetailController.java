package com.sda.shopzilla.shopzilla.controller;

import com.sda.shopzilla.shopzilla.dto.Cart;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.SessionAttributes;

@Controller
@SessionAttributes("cart")
public class DetailController {
    @GetMapping("/details")
    public String index() {
        return "product-detail";
    }
}
