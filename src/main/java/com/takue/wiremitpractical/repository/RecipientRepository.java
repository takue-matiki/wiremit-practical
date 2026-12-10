package com.takue.wiremitpractical.repository;


import com.takue.wiremitpractical.entity.Recipient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecipientRepository
        extends JpaRepository<Recipient, Long> {
}

