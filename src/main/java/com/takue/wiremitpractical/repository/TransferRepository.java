package com.takue.wiremitpractical.repository;


import com.takue.wiremitpractical.entity.Transfer;
import com.takue.wiremitpractical.entity.TransferStatus;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransferRepository
        extends JpaRepository<Transfer, Long> {

    List<Transfer> findByCustomerIdOrderByCreatedAtDesc(
            Long customerId
    );

    List<Transfer> findByCustomerIdAndStatusOrderByCreatedAtDesc(
            Long customerId,
            TransferStatus status
    );
}

