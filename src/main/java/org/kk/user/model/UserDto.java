package org.kk.user.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class UserDto {
    private UUID id;

    private String fullName;

    private String userName;

    private String email;

    private String rawPassword;

    private Instant createdAt;

    private Set<Role> roles = new HashSet<>();
}
