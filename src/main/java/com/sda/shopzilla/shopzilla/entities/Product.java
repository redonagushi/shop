package com.sda.shopzilla.shopzilla.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Generated;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Generated
@Entity
@Table(name = "Product")
public class Product {

    @Id
    @Column(name = "id", length = 10)
    private int id;

    @Column(name = "Title", length = 20)
    private String Title;

    @Column(name = "Description", length = 200)
    private String Description;

    @Column(name = "Price", length = 5)
    private int Price;

    @Column(name = "imageUrl", length = 100)
    private String imageUrl;

    @Column(name = "categoryId", length = 100)
    private int categoryId;

}
