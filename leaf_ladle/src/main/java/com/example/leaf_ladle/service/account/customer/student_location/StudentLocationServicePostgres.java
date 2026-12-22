package com.example.leaf_ladle.service.account.customer.student_location;

import com.example.leaf_ladle.entity.account.customer.StudentLocation;
import com.example.leaf_ladle.repository.account.customer.StudentLocationRepositoryPostgres;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class StudentLocationServicePostgres implements StudentLocationService {
    private final StudentLocationRepositoryPostgres studentLocationRepository;

    public StudentLocationServicePostgres(StudentLocationRepositoryPostgres studentLocationRepository) {
        this.studentLocationRepository = studentLocationRepository;
    }

    @Override
    public StudentLocation saveLocation(StudentLocation studentLocation){
        return studentLocationRepository.save(studentLocation);
    }
}
