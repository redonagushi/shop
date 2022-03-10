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
@Table(name="Order")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Generated
public class Order {

    @Id
    @Column(name = "id", length = 10)
    private int id;

    @Column(name = "userId", length = 20)
    private int userId;

    @Column(name = "totalCost", length = 200)
    private int totalCost;



}
