package com.example.leaf_ladle.repository.account.customer;

import com.example.leaf_ladle.entity.account.customer.CustomerLocation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerLocationRepositoryPostgres extends JpaRepository<CustomerLocation, UUID> {
}
