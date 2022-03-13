package com.sda.shopzilla.shopzilla.service.product;

import com.sda.shopzilla.shopzilla.entities.Category;
import com.sda.shopzilla.shopzilla.entities.Product;
import com.sda.shopzilla.shopzilla.repositories.CategoryRepository;
import com.sda.shopzilla.shopzilla.repositories.ProductRepository;

import com.sda.shopzilla.shopzilla.utils.ProductListFilter;
import org.apache.commons.lang3.StringUtils;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductServiceImpl(final ProductRepository clientRepository, final CategoryRepository categoryRepository) {
        this.productRepository = clientRepository;
        this.categoryRepository = categoryRepository;
    }


    @Override
    public List<Product> getFeaturedProducts() {
        return productRepository.getFeaturedProducts();
    }

    @Override
    public List<Product> getRecentProducts() {
        return productRepository.getRecentProducts();
    }

    @Override
    public List<Product> getProducts(ProductListFilter filter) {
        if (filter != null && filter.getCategoryId() != null && !filter.getCategoryId().isEmpty()) {
            Category category = categoryRepository.getById(UUID.fromString(filter.getCategoryId()));
            if (category != null)
                filter.setCategoryName(category.getName());
        }

        return productRepository.getList(
                StringUtils.isNotBlank(filter.getCategoryId()) ? filter.getCategoryId() : null,
                StringUtils.isNotBlank(filter.getQuery()) ? filter.getQuery() : null
        );
    }

    @Override
    public Product getProductById(String id) {
        try {
            Product product = productRepository.getById(UUID.fromString(id));
            product.setViews(product.getViews() + 1);
            productRepository.save(product);
            return product;
        } catch (DataAccessException ex) {
            ex.printStackTrace();
        }
        return null;

    }

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public UUID save(SaveProductRequest request) {
        return null;
    }


    @Override
    public void createDummyProducts() {
        Category menCategory = Category.builder()
                .name("MEN")
                .build();
        categoryRepository.save(menCategory);

        Category womenCategory = Category.builder()
                .name("WOMEN")
                .build();
        categoryRepository.save(womenCategory);


        Product womanProduct = Product.builder()
                .createdAt(LocalDateTime.now())
                .categoryId(womenCategory.getId())
                .name("")
                .description("")
                .price(28)
                .views(2)
                .image("product-1.jpg")
                .sale(false)
                .featured(true)
                .featureImage("product-1.jpg")
                .build();

        productRepository.save(womanProduct);

        Product womanProduct1 = Product.builder()
                .createdAt(LocalDateTime.now())
                .categoryId(womenCategory.getId())
                .name("")
                .description("")
                .price(35)
                .views(2)
                .image("product-2.jpg")
                .sale(false)
                .featured(true)
                .featureImage("product-2.jpg")
                .build();

        productRepository.save(womanProduct1);

        Product womanProduct2 = Product.builder()
                .createdAt(LocalDateTime.now())
                .categoryId(womenCategory.getId())
                .name("Black Buckle Strap Pinafore Dress")
                .description("Black Buckle Strap Pinafore Dress")
                .price(500)
                .views(2)
                .image("product-3.jpg")
                .sale(false)
                .featured(false)
                .featureImage("product-3.jpg")
                .build();

        productRepository.save(womanProduct2);

        Product womanProduct3 = Product.builder()
                .createdAt(LocalDateTime.now())
                .categoryId(womenCategory.getId())
                .name("Black Leather Look Woven Shopper Bag")
                .description("Black Leather Look Woven Shopper Bag")
                .price(35)
                .views(2)
                .image("product-4.jpg")
                .sale(false)
                .featured(false)
                .featureImage("product-4.jpg")
                .build();

        productRepository.save(womanProduct3);

        Product womanProduct4 = Product.builder()
                .createdAt(LocalDateTime.now())
                .categoryId(womenCategory.getId())
                .name("Black Leather Look Yip Trim Lace Up Chunky Boots")
                .description("Black Leather Look Yip Trim Lace Up Chunky Boots")
                .price(45)
                .views(2)
                .image("product-5.jpg")
                .sale(false)
                .featured(false)
                .featureImage("product-5.jpg")
                .build();

        productRepository.save(womanProduct4);

        Product womanProduct5 = Product.builder()
                .createdAt(LocalDateTime.now())
                .categoryId(womenCategory.getId())
                .name("Black Leather Strappy Flat Sandals")
                .description("Black Leather Strappy Flat Sandals")
                .price(22)
                .views(2)
                .image("product-6.jpg")
                .sale(false)
                .featured(false)
                .featureImage("product-6.jpg")
                .build();

        productRepository.save(womanProduct5);
        Product womanProduct6 = Product.builder()
                .createdAt(LocalDateTime.now())
                .categoryId(womenCategory.getId())
                .name("Mid Pink Ribbed Twist Open Back Mini Dress")
                .description("Mid Pink Ribbed Twist Open Back Mini Dress")
                .price(40)
                .views(2)
                .image("product-7.jpg")
                .sale(false)
                .featured(false)
                .featureImage("product-7.jpg")
                .build();

        productRepository.save(womanProduct6);
        Product womanProduct7 = Product.builder()
                .createdAt(LocalDateTime.now())
                .categoryId(womenCategory.getId())
                .name("Black Poplin Shirred Bardot Top")
                .description("Black Poplin Shirred Bardot Top")
                .price(25)
                .views(2)
                .image("product-8.jpg")
                .sale(false)
                .featured(false)
                .featureImage("product-8.jpg")
                .build();

        productRepository.save(womanProduct7);
        Product womanProduct8 = Product.builder()
                .createdAt(LocalDateTime.now())
                .categoryId(womenCategory.getId())
                .name("Black Rose Lips Lamour Logo T-shirt")
                .description("Black Rose Lips Lamour Logo T-shirt")
                .price(22)
                .views(2)
                .image("product-9.jpg")
                .sale(false)
                .featured(false)
                .featureImage("product-9.jpg")
                .build();

    }
}
