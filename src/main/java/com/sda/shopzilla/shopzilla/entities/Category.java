package com.sda.shopzilla.shopzilla.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Generated;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "Category")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Generated
public class Category {

    @Id
    @Column(name = "id", length = 10)
    private Integer id;

    @Column(name = "Name", length = 10)
    private String Name;

    @OneToMany(mappedBy="category")
    private List<Product> product;

}
