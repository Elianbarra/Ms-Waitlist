package com.example.waitlist.strategy;

import com.example.waitlist.domain.WaitlistTier;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class StandardWaitlistTierStrategy implements WaitlistTierStrategy {

    @Override
    public Set<String> supportedValues() {
        return Set.of("STANDARD", "BASIC", "DEFAULT");
    }

    @Override
    public WaitlistTier resolveTier() {
        return WaitlistTier.STANDARD;
    }
}
