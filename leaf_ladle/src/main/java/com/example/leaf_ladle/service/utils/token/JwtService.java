package com.example.leaf_ladle.service.utils.token;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;


public interface JwtService {
    public String generateToken(Authentication authentication);
}
