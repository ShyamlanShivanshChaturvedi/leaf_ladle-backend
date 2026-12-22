package com.example.leaf_ladle.service.account.customer;

import com.example.leaf_ladle.dto.account.customer.CreateCustomerAccountByGoogleResponseDto;
import com.example.leaf_ladle.dto.account.customer.student.CreateStudentAccountRequestDto;
import com.example.leaf_ladle.dto.account.customer.student.CreateStudentAccountResponseDto;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;

import javax.management.relation.RoleNotFoundException;


public interface AccountService {
    public CreateStudentAccountResponseDto createStudentAccount(CreateStudentAccountRequestDto accountRequest) throws RoleNotFoundException;
    public CreateCustomerAccountByGoogleResponseDto createCustomerAccountByGoogle(String provider, OidcUser oidcUser) throws RoleNotFoundException;
}
