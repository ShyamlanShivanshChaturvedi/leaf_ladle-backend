package com.example.leaf_ladle.service.account.customer.customer_location;

import com.example.leaf_ladle.entity.account.customer.CustomerLocation;
import com.example.leaf_ladle.entity.account.customer.StudentLocation;
import com.example.leaf_ladle.repository.account.customer.CustomerLocationRepositoryPostgres;
import com.example.leaf_ladle.repository.account.customer.StudentLocationRepositoryPostgres;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class CustomerLocationServicePostgres implements CustomerLocationService{
    private final CustomerLocationRepositoryPostgres customerLocationRepository;
    public CustomerLocationServicePostgres(CustomerLocationRepositoryPostgres customerLocationRepository) {
        this.customerLocationRepository = customerLocationRepository;
    }

    @Override
    public CustomerLocation saveLocation(CustomerLocation customerLocation){
        return customerLocationRepository.save(customerLocation);
    }
}
