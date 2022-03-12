package com.sda.shopzilla.shopzilla.controller;

import com.sda.shopzilla.shopzilla.dto.Cart;
import com.sda.shopzilla.shopzilla.service.category.CategoryService;
import com.sda.shopzilla.shopzilla.service.product.ProductService;
import com.sda.shopzilla.shopzilla.utils.ProductListFilter;
import org.springframework.stereotype.Component;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;

@Component
public class BaseController {
    // REFER: https://www.baeldung.com/spring-mvc-session-attributes
    @ModelAttribute("cart")
    public Cart cart() {
        return new Cart();
    }

    @ModelAttribute("filter")
    public ProductListFilter filter() {
        return new ProductListFilter();
    }



    /*public BaseController(final ProductService productService, final CategoryService categoryService) {
        this.productService = productService;
        this.categoryService = categoryService;
    }

    public void initModelMap(ModelMap map) {
        map.addAttribute("rootCategories", categoryService.getRootCategories());
    }*/
}
