package com.sda.shopzilla.shopzilla.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;


@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Generated
@Table(name = "sz_product")
public class Product {

    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name="uuid2", strategy = "uuid2")
    @Column(name = "id", updatable = false, nullable = false)
    @Type(type = "org.hibernate.type.UUIDCharType")
    protected UUID id;

    @Column(name = "name")
    protected String name;

    @Column(name = "description")
    protected String description;

    @Column(name = "price")
    protected double price = 0;

    @Column(name = "image")
    protected String image;

    @Column(name = "sale")
    protected boolean sale = false;

    @Column(name = "sale_price")
    protected double salePrice = 0;

    @Column(name = "views")
    protected int views = 0;

    @Column(name = "featured")
    protected boolean featured = false;

    @Column(name = "featured_image")
    protected String featureImage;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "category_id")
    @Type(type = "org.hibernate.type.UUIDCharType")
    protected UUID categoryId;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(insertable = false, updatable = false, name = "category_id")
    protected Category category;
}
