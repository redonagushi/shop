package com.sda.shopzilla.shopzilla.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

@Controller
@SessionAttributes(value = {"cart", "filter"})
public class DetailController extends BaseController{
    @GetMapping("/details")
    public String index() {
        return "product-detail";
    }
}
