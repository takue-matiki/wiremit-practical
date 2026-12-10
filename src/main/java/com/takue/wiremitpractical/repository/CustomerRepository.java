package com.takue.wiremitpractical.repository;


import com.takue.wiremitpractical.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository
        extends JpaRepository<Customer, Long> {
}

