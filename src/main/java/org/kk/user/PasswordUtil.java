package org.kk.user;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public final class PasswordUtil {

    // Default strength is 10 (log rounds); higher values increase CPU cost
    private static final PasswordEncoder ENCODER = new BCryptPasswordEncoder();

    private PasswordUtil() {
    }

    /**
     * Converts a plain-text password into a salted BCrypt hash.
     */
    public static String hashPassword(String rawPassword) {
        if (rawPassword == null || rawPassword.isBlank()) {
            throw new IllegalArgumentException("Raw password must not be null or blank");
        }
        return ENCODER.encode(rawPassword);
    }

    /**
     * Verifies a plain-text password against an existing BCrypt hash.
     * Returns true if they match, false otherwise.
     */
    public static boolean matchesPassword(String rawPassword, String passwordHash) {
        if (rawPassword == null || passwordHash == null || passwordHash.isBlank()) {
            return false;
        }
        return ENCODER.matches(rawPassword, passwordHash);
    }
}