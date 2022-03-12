package com.sda.shopzilla.shopzilla.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Generated;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Type;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name="sz_order")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Generated
public class Order {

    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name="uuid2", strategy = "uuid2")
    @Column(name = "id", updatable = false, nullable = false)
    @Type(type = "org.hibernate.type.UUIDCharType")
    protected UUID id;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "address")
    protected String address;

    @Column(name = "total")
    protected double total;

    @Column(name = "user_id")
    @Type(type = "org.hibernate.type.UUIDCharType")
    protected UUID userId;

    @Column(name = "username")
    protected String userName;

    @OneToMany(mappedBy = "order")
    protected List<OrderItem> items;

}
