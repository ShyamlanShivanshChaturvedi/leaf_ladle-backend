package com.example.leaf_ladle.repository.account.customer;


import com.example.leaf_ladle.entity.account.customer.CustomerAccount;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CustomerAccountRepositoryPostgres extends JpaRepository<CustomerAccount, UUID> {
    @EntityGraph(attributePaths = "roles")
    Optional<CustomerAccount> findByEmail(String email);

    @EntityGraph(attributePaths = "roles")
    Optional<CustomerAccount> findByProviderAndProviderSubject(
            String provider,
            String providerSubject
    );
}
