package com.sda.shopzilla.shopzilla.controller;

import com.sda.shopzilla.shopzilla.dto.Cart;
import com.sda.shopzilla.shopzilla.service.category.CategoryService;
import com.sda.shopzilla.shopzilla.service.product.ProductService;
import com.sda.shopzilla.shopzilla.utils.ProductListFilter;
import org.springframework.stereotype.Component;
import org.springframework.ui.ModelMap;

@Component
public class BaseController {
    protected final ProductService productService;
    protected final CategoryService categoryService;

    public BaseController(final ProductService productService, final CategoryService categoryService) {
        this.productService = productService;
        this.categoryService = categoryService;
    }

    public void initModelMap(ModelMap map) {
        map.addAttribute("rootCategories", categoryService.getRootCategories());
        map.addAttribute("filter", new ProductListFilter());
    }

    public void loadCart(ModelMap model, Cart cart) {
        if (cart != null) {
            model.addAttribute("cart", cart);
        } else {
            model.addAttribute("cart", new Cart());
        }
    }
}
