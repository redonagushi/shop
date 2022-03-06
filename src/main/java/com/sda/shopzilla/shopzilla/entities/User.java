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
@Table(name = "User")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Generated
public class User {

    @Id
    @Column(name = "id", length = 10)
    private int id;

    @Column(name = "Name", length = 10)
    private String Name;

    @Column(name = "Surname", length = 10)
    private String Surname;

    @Column(name = "Email", length = 10)
    private String Email;

    @Column(name = "Phone", length = 10)
    private String Phone;

    @Column(name = "Username", length = 10)
    private String Username;

}

