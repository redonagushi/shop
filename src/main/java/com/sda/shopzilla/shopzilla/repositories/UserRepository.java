package com.sda.shopzilla.shopzilla.repositories;

import com.sda.shopzilla.shopzilla.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
}
