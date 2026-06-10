package com.example.waitlist.service;

import com.example.waitlist.dto.CreateWaitlistRequest;
import com.example.waitlist.factory.WaitlistEntryFactory;
import com.example.waitlist.repository.InMemoryWaitlistRepository;
import com.example.waitlist.strategy.WaitlistTierStrategyResolver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class WaitlistServiceTest {

    private WaitlistService waitlistService;

    @BeforeEach
    void setUp() {
        waitlistService = new WaitlistService(
                new InMemoryWaitlistRepository(),
                new WaitlistEntryFactory(),
                new WaitlistTierStrategyResolver(java.util.List.of(
                        new com.example.waitlist.strategy.StandardWaitlistTierStrategy(),
                        new com.example.waitlist.strategy.PriorityWaitlistTierStrategy()
                ))
        );
    }

    @Test
    void shouldCreateWaitlistEntry() {
        var response = waitlistService.create(new CreateWaitlistRequest("Lucia", "lucia@example.com", "priority"));

        assertThat(response.email()).isEqualTo("lucia@example.com");
        assertThat(response.tier().name()).isEqualTo("PRIORITY");
        assertThat(waitlistService.findAll()).hasSize(1);
    }
}
