package com.sda.shopzilla.shopzilla.controller;

import com.sda.shopzilla.shopzilla.entities.Product;
import com.sda.shopzilla.shopzilla.service.category.CategoryService;
import com.sda.shopzilla.shopzilla.service.product.ProductService;
import com.sda.shopzilla.shopzilla.utils.ProductListFilter;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

@Controller
@SessionAttributes(value = {"cart", "filter"})
public class ProductController extends BaseController {

    protected final ProductService productService;
    protected final CategoryService categoryService;

    public ProductController(ProductService productService, CategoryService categoryService) {
        this.productService = productService;
        this.categoryService = categoryService;
    }

    @GetMapping("/products")
    public String getProducts(ModelMap modelMap, ProductListFilter filter) {
        return filterProducts(filter, modelMap);
    }

    @PostMapping("/products")
    public String filterProducts(@ModelAttribute ProductListFilter filter, ModelMap model) {

        model.addAttribute("products", productService.getProducts(filter));
        model.addAttribute("filter", filter);
        model.addAttribute("categories", categoryService.getCategories());
        return "product-list";
    }

    @GetMapping("/product-detail/{id}")
    public String productDetail(@PathVariable String id, ModelMap modelMap) {
        Product product = productService.getProductById(id);
        modelMap.addAttribute("product", product);
        return "product-detail";
    }

    @GetMapping("/products/category/{id}")
    public String filterByCategory(@PathVariable String id, ModelMap modelMap, @ModelAttribute("filter") ProductListFilter filter) {
        filter.setCategoryId(id);
        return filterProducts(filter, modelMap);
    }
}