package com.example.leaf_ladle.service.account.customer;


import com.example.leaf_ladle.entity.account.customer.CustomerAccount;
import com.example.leaf_ladle.entity.account.customer.CustomerAccountUserDetails;
import com.example.leaf_ladle.repository.account.customer.CustomerAccountRepositoryPostgres;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AccountUserDetailsService implements UserDetailsService {
    private final CustomerAccountRepositoryPostgres accountRepository;

    public AccountUserDetailsService(CustomerAccountRepositoryPostgres accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        CustomerAccount account = accountRepository.findByEmail(email)
                .orElseThrow(
                        () -> new UsernameNotFoundException(
                                "Account not found!"
                        )
                );
        return new CustomerAccountUserDetails(account);
   }
}
