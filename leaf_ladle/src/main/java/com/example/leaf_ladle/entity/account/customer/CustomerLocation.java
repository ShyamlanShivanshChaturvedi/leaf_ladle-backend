package com.example.leaf_ladle.entity.account.customer;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity(name = "customer_location")
@Builder
public class CustomerLocation {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "location_id")
    private UUID locationId;

    private String country;
    private String locality;
    private String region;
    @Column(name = "postal_code")
    private String postalCode;
    @Column(name = "street_address")
    private String streetAddress;

    @ManyToOne(optional = true)
    @JoinColumn(
            name = "account_id"
    )
    private CustomerAccount account;
}
