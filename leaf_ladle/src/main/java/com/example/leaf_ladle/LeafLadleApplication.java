package com.example.leaf_ladle;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class LeafLadleApplication {

    public static void main(String[] args) {
        SpringApplication.run(LeafLadleApplication.class, args);
    }

}
