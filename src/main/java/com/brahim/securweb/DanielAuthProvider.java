package com.brahim.securweb;

import org.jspecify.annotations.Nullable;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collections;


public class DanielAuthProvider implements AuthenticationProvider {
    @Override
    public @Nullable Authentication authenticate(Authentication authentication) throws AuthenticationException {
  //curl -u "Daniel:toto"  http://localhost:8080/private
      var auth =  (UsernamePasswordAuthenticationToken) authentication;

       if("Daniel".equals(auth.getName())){
           return
                   new  UsernamePasswordAuthenticationToken
                           ("Daniel", null,
                                   Collections.singleton(new SimpleGrantedAuthority("ROLE_admin")));
       }
        return null;
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
