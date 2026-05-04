package com.brahim.securweb;




import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.access.intercept.AuthorizationFilter;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.util.ArrayList;
import java.util.List;
//AbstractConfiguredSecurityBuilder
//public final class HttpSecurity extends AbstractConfiguredSecurityBuilder<DefaultSecurityFilterChain, HttpSecurity> implements SecurityBuilder<DefaultSecurityFilterChain>, HttpSecurityBuilder<HttpSecurity> {

//
public class RobotConfigurer extends AbstractHttpConfigurer<RobotConfigurer, HttpSecurity> {

    private final List<String> passwords = new ArrayList<>();

    public RobotConfigurer password(String  password) {
      this.passwords.add(password);
      return  this;
    }

    @Override
    public void init(HttpSecurity http) {
        //super.init(builder);
     var   robotAuthenticationProvider    =  new RobotAuthenticationProvider(passwords);
        http.authenticationProvider(robotAuthenticationProvider);

    }

    @Override
    public void configure(HttpSecurity http) {
       // super.configure(builder);
        var manager = http.getSharedObject(AuthenticationManager.class);
        http.addFilterBefore(new RobotFilter(manager), UsernamePasswordAuthenticationFilter.class);
    }
}
