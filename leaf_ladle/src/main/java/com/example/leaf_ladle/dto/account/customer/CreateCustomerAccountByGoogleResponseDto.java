package com.example.leaf_ladle.dto.account.customer;

import lombok.*;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateCustomerAccountByGoogleResponseDto {
    private String userName;
    private Instant createdAt;
}
