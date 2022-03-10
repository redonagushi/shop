package com.sda.shopzilla.shopzilla.utils;

import lombok.Data;

@Data
public class ProductListFilter {
    protected String query;
    protected String categoryId;
    protected String categoryName;
}
