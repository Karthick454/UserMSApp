package org.kk.user.model;

import lombok.Getter;

@Getter
public enum Permission {
    READ("READ"),
    WRITE("WRITE");

    private final String authority;

    Permission(String authority) {
        this.authority = authority;
    }

}