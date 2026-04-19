package com.scalar.userService.UserService.Security.Services;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.scalar.userService.UserService.Models.Role;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;

@Setter
@JsonDeserialize
@NoArgsConstructor
public class GrantedCustomAuthorityImpl implements GrantedAuthority {
    private String authority;

    public GrantedCustomAuthorityImpl(Role role) {
        this.authority = "ROLE_"  + role.getName();
    }

    @Override
    public String getAuthority() {
        return authority;
    }
}
