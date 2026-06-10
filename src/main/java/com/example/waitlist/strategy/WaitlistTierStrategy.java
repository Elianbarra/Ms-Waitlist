package com.example.waitlist.strategy;

import com.example.waitlist.domain.WaitlistTier;

import java.util.Set;

public interface WaitlistTierStrategy {

    Set<String> supportedValues();

    WaitlistTier resolveTier();
}
