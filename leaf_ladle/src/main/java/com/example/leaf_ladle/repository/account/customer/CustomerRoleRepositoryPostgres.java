package com.example.leaf_ladle.repository.account.customer;

import com.example.leaf_ladle.entity.account.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CustomerRoleRepositoryPostgres extends JpaRepository<Role, UUID> {
    public Optional<Role> getRoleByRoleName(String roleName);
}
