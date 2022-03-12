package com.sda.shopzilla.shopzilla.controller;


import com.sda.shopzilla.shopzilla.entities.Product;
import com.sda.shopzilla.shopzilla.service.category.CategoryService;
import com.sda.shopzilla.shopzilla.service.product.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController extends BaseController {
    public HomeController(ProductService productService, CategoryService categoryService) {
        super(productService, categoryService);
    }

    @GetMapping("/")
    public String index(ModelMap map) {
        initModelMap(map);

        List<Product> featuredProducts = productService.getFeaturedProducts();
        map.addAttribute("page", "home");
        map.addAttribute("featuredProducts", featuredProducts);
        map.addAttribute("recentProducts", productService.getRecentProducts());
        return "home";
    }
}
