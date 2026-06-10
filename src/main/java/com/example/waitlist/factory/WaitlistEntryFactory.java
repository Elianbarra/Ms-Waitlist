package com.example.waitlist.factory;

import com.example.waitlist.domain.WaitlistEntry;
import com.example.waitlist.domain.WaitlistStatus;
import com.example.waitlist.domain.WaitlistTier;
import com.example.waitlist.dto.CreateWaitlistRequest;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.UUID;

@Component
public class WaitlistEntryFactory {

    public WaitlistEntry create(CreateWaitlistRequest request, WaitlistTier tier) {
        return new WaitlistEntry(
                UUID.randomUUID(),
                request.name().trim(),
                request.email().trim().toLowerCase(),
                tier,
                WaitlistStatus.PENDING,
                OffsetDateTime.now(ZoneOffset.UTC)
        );
    }
}
