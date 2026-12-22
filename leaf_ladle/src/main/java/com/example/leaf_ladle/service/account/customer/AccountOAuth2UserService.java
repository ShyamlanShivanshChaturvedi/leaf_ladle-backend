package com.example.leaf_ladle.service.account.customer;

import org.jspecify.annotations.Nullable;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import javax.management.relation.RoleNotFoundException;

@Service
public class AccountOAuth2UserService implements OAuth2UserService<OidcUserRequest,OidcUser> {
    private final OidcUserService oidcUserService;
    private final AccountService accountService;

    public AccountOAuth2UserService(AccountService accountService) {
        this.oidcUserService = new OidcUserService();
        this.accountService = accountService;
    }

    @Override
    public @Nullable OidcUser loadUser(OidcUserRequest userRequest) throws OAuth2AuthenticationException {
        OidcUser oidcUser =
                oidcUserService.loadUser(userRequest);
        String provider = userRequest.getClientRegistration().getRegistrationId();

        try {
            accountService.createCustomerAccountByGoogle(provider,oidcUser);
        } catch (RoleNotFoundException e) {
            throw new RuntimeException(e);
        }
        return oidcUser;
    }
}
