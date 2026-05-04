package com.brahim.securweb;

import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;

import java.util.List;

public class RobotAuthenticationProvider  implements AuthenticationProvider {

    private final List<String> passwords;

    public RobotAuthenticationProvider(List<String> passwords) {
        this.passwords = passwords;
    }

    @Override
    public @Nullable Authentication authenticate(Authentication authentication) throws AuthenticationException {
        var auth = (RobotAuthentification) authentication;
        if (passwords.contains(auth.getCredentials())) {
                return  RobotAuthentification.authenticated();
        } else {
            return null;
        }
    }
    @Override
    public boolean supports(Class<?> authentication) {
        return RobotAuthentification.class.isAssignableFrom(authentication);
    }
}
