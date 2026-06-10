package com.example.waitlist.factory;

import com.example.waitlist.domain.WaitlistTier;
import com.example.waitlist.dto.CreateWaitlistRequest;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class WaitlistEntryFactoryTest {

    private final WaitlistEntryFactory factory = new WaitlistEntryFactory();

    @Test
    void shouldNormalizeEmailAndName() {
        var request = new CreateWaitlistRequest("  Ana Lopez  ", "  ANA@EXAMPLE.COM  ", null);

        var entry = factory.create(request, WaitlistTier.STANDARD);

        assertThat(entry.name()).isEqualTo("Ana Lopez");
        assertThat(entry.email()).isEqualTo("ana@example.com");
        assertThat(entry.tier()).isEqualTo(WaitlistTier.STANDARD);
    }
}
