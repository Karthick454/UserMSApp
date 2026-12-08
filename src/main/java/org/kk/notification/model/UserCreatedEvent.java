package org.kk.notification.model;

import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

@Builder
public record UserCreatedEvent(
        UUID id,
        String userName,
        String fullName,
        String email,
        Instant createdAt
) {
}
