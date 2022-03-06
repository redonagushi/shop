package com.sda.shopzilla.shopzilla.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
@Controller

public class CartController {

        @GetMapping("/cart")
        public String index() {
            return "cart";
        }
    }


