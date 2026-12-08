package org.kk.user.model;

import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.HashSet;
import java.util.Set;

@Getter
public enum Role {

    ROLE_USER(Set.of(Permission.READ)),
    ROLE_ADMIN(Set.of(Permission.READ, Permission.WRITE));

    private final Set<Permission> permissions;

    Role(Set<Permission> permissions) {
        this.permissions = permissions;
    }

    public Set<Permission> getPermissions() {
        return permissions;
    }

    public Set<GrantedAuthority> toAuthorities() {
        Set<GrantedAuthority> authorities = new HashSet<>();
        // Spring Security's hasRole("ADMIN") expects "ROLE_ADMIN"
        authorities.add(new SimpleGrantedAuthority(this.name()));

        for (Permission permission : this.permissions) {
            authorities.add(new SimpleGrantedAuthority(permission.getAuthority()));
        }
        return authorities;
    }
}