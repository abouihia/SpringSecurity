package com.brahim.securweb;

import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.ObjectPostProcessor;
import org.springframework.security.oauth2.client.oidc.authentication.OidcAuthorizationCodeAuthenticationProvider;

public class RateLimitePostProcessor <T extends AuthenticationProvider> implements ObjectPostProcessor<T> {
    private Class<T> clazz;

	public RateLimitePostProcessor(Class<T> clazz) {
        this.clazz = clazz;
    }

    @Override
    public <O extends T> O postProcess(O object) {
        if (clazz.isAssignableFrom(object.getClass())) {
            return  (O) new RateLimiteOpenIdProvider(((OidcAuthorizationCodeAuthenticationProvider) object));
        }
        return object;
    }
}
