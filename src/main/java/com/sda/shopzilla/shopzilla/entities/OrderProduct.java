package com.sda.shopzilla.shopzilla.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Generated;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "OrderProduct")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Generated
public class OrderProduct {
    @Id
    @Column(name = "id", length = 10)
    private int id;

    @Column(name = "productId", length = 10)
    private int productId;

    @Column(name = "productPrice", length = 10)
    private int productPrice;

    @Column(name = "productTitle", length = 10)
    private String productTitle;

    @Column(name = "productDescription", length = 10)
    private String productDescription;

    @Column(name = "orderId", length = 10)
    private int orderId;

    @Column(name = "productProducer", length = 10)
    private String productProducer;

}
