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
@Table(name="Producer")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Generated
public class Producer {

    @Id
    @Column(name="id", length = 10)
    private int id;

    @Column(name="Name", length = 10)
    private String Name ;

}
