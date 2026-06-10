package com.example.waitlist.dto;

import com.example.waitlist.domain.WaitlistStatus;
import com.example.waitlist.domain.WaitlistTier;

import java.time.OffsetDateTime;
import java.util.UUID;

public record WaitlistResponse(
        UUID id,
        String name,
        String email,
        WaitlistTier tier,
        WaitlistStatus status,
        OffsetDateTime createdAt
) {
}
