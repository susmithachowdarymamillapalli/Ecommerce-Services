package com.scalar.userService.UserService.Security.Services;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.scalar.userService.UserService.Models.Role;
import com.scalar.userService.UserService.Models.User;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Setter
@JsonDeserialize
@NoArgsConstructor
public class CustomUserDetailsImpl implements UserDetails {
    private boolean accountNonLocked;
    private boolean credentialsNonExpired;
    private boolean accountNonExpired;
    private boolean enabled;
    private String username;
    private String password;
    private List<GrantedAuthority> authorities;

    public CustomUserDetailsImpl(User user) {
        this.username = user.getEmail();
        this.password = user.getHashedPassword();
        this.accountNonLocked = true;
        this.credentialsNonExpired = true;
        this.enabled = true;
        this.accountNonExpired = true;

        this.authorities = new ArrayList<>();

        for(Role role : user.getRoles()) {
            authorities.add(new GrantedCustomAuthorityImpl(role));
        }
    }

    @Override
    public boolean isAccountNonExpired() {
        return accountNonExpired;
    }

    @Override
    public boolean isAccountNonLocked() {
        return accountNonLocked;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return credentialsNonExpired;
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        //Here, we need to return an object of GrantedAuthority
        //So, we will create a custom class
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }
}
