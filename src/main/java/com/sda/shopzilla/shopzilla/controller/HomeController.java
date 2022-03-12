package com.sda.shopzilla.shopzilla.controller;


import com.sda.shopzilla.shopzilla.entities.Product;
import com.sda.shopzilla.shopzilla.service.category.CategoryService;
import com.sda.shopzilla.shopzilla.service.product.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.util.List;

@Controller
@SessionAttributes(value = {"cart", "filter"})
public class HomeController extends BaseController {

    protected final ProductService productService;
    protected final CategoryService categoryService;

    public HomeController(ProductService productService, CategoryService categoryService) {
        this.productService = productService;
        this.categoryService = categoryService;
    }

    @GetMapping("/")
    public String index(ModelMap map) {

        List<Product> featuredProducts = productService.getFeaturedProducts();
        map.addAttribute("page", "home");
        map.addAttribute("featuredProducts", featuredProducts);
        map.addAttribute("recentProducts", productService.getRecentProducts());
        return "home";
    }
}
