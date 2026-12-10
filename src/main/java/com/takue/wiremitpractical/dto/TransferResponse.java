package com.takue.wiremitpractical.dto;


import com.takue.wiremitpractical.entity.TransferStatus;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record TransferResponse(
        Long id,
        Long customerId,
        Long recipientId,
        BigDecimal amount,
        BigDecimal fee,
        BigDecimal total,
        TransferStatus status,
        OffsetDateTime createdAt
) {
}

