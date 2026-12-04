package com.example.firstjavacrudrest.service;

import com.example.firstjavacrudrest.model.Customer;
import com.example.firstjavacrudrest.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Transactional(readOnly = true)
    public List<Customer> findAll(String name) {
        if (name == null || name.isBlank()) {
            return customerRepository.findAll();
        }
        return customerRepository
                .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name);
    }

    @Transactional(readOnly = true)
    public Customer findById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
    }

    public Customer create(Customer customer) {
        ensureEmailIsAvailable(customer.getEmail(), null);
        return customerRepository.save(customer);
    }

    public Customer update(Long id, Customer updatedCustomer) {
        Customer existingCustomer = findById(id);
        ensureEmailIsAvailable(updatedCustomer.getEmail(), id);

        existingCustomer.setFirstName(updatedCustomer.getFirstName());
        existingCustomer.setLastName(updatedCustomer.getLastName());
        existingCustomer.setEmail(updatedCustomer.getEmail());
        return customerRepository.save(existingCustomer);
    }

    public void delete(Long id) {
        Customer customer = findById(id);
        customerRepository.delete(customer);
    }

    @Transactional(readOnly = true)
    public long count() {
        return customerRepository.count();
    }

    private void ensureEmailIsAvailable(String email, Long currentCustomerId) {
        customerRepository.findByEmailIgnoreCase(email).ifPresent(existingCustomer -> {
            if (!existingCustomer.getId().equals(currentCustomerId)) {
                throw new DuplicateEmailException(email);
            }
        });
    }
}
