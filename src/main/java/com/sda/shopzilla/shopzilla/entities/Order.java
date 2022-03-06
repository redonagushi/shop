package com.sda.shopzilla.shopzilla.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Generated;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name="Order")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Generated
public class Order {

    @Id
    @Column(name = "id", length = 10)
    private Integer id;

    @Column(name = "user_id", length = 20)
    private int userId;

    @Column(name = "totalCost", length = 200)
    private int totalCost;

    @OneToMany(mappedBy="order")
    private List<Order> orders;

    @ManyToOne
    @JoinColumn(name="user_id", nullable=false)
    private User users ;

}
