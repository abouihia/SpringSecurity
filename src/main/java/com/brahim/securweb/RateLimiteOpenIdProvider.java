package com.brahim.securweb;

import org.ietf.jgss.Oid;
import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.oauth2.client.authentication.OAuth2LoginAuthenticationToken;
import org.springframework.security.oauth2.client.oidc.authentication.OidcAuthorizationCodeAuthenticationProvider;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

public class RateLimiteOpenIdProvider  implements AuthenticationProvider {


    private final Map<String, Instant>  cache  = new HashMap<>();


    private OidcAuthorizationCodeAuthenticationProvider delegate;

    public RateLimiteOpenIdProvider(OidcAuthorizationCodeAuthenticationProvider delegate) {
        this.delegate = delegate;
    }

    @Override
    public @Nullable Authentication authenticate(Authentication authentication) throws AuthenticationException {
     var  authenticateParent  = (OAuth2LoginAuthenticationToken) delegate.authenticate(authentication);
       var oidUser = (OidcUser) authenticateParent.getPrincipal();
       var email  = oidUser.getEmail();
       
       if( renewCache(email)){
           return  authenticateParent;
           
       }else{
            throw new BadCredentialsException("Not so fast 😧");
       }

    }

    private boolean renewCache(String email) {
     var  instant =   cache.get(email);
     var now  = Instant.now();
      if( instant == null ||  instant.plusSeconds(60).isBefore(now) ){
          cache.put(email, now);
          return  true;
      }
        return  false;
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return delegate.supports(authentication);
    }
}
