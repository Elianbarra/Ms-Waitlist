package com.example.waitlist.strategy;

import com.example.waitlist.domain.WaitlistTier;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class PriorityWaitlistTierStrategy implements WaitlistTierStrategy {

    @Override
    public Set<String> supportedValues() {
        return Set.of("PRIORITY", "VIP");
    }

    @Override
    public WaitlistTier resolveTier() {
        return WaitlistTier.PRIORITY;
    }
}
