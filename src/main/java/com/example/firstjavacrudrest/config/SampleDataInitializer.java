package com.example.firstjavacrudrest.config;

import com.example.firstjavacrudrest.model.Customer;
import com.example.firstjavacrudrest.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SampleDataInitializer {

    @Bean
    CommandLineRunner loadSampleCustomers(CustomerRepository customerRepository) {
        return args -> {
            if (customerRepository.count() == 0) {
                customerRepository.saveAll(List.of(
                        new Customer("John", "Smith", "john.smith@example.com"),
                        new Customer("Jane", "Doe", "jane.doe@example.com"),
                        new Customer("Alex", "Johnson", "alex.johnson@example.com"),
                        new Customer("Maria", "Garcia", "maria.garcia@example.com"),
                        new Customer("Sam", "Brown", "sam.brown@example.com")
                ));
            }
        };
    }
}
