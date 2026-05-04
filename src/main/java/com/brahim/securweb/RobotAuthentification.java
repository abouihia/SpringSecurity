package com.brahim.securweb;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class RobotAuthentification implements Authentication {

     private  final List<SimpleGrantedAuthority> authorities;
     private   final boolean isAuthenticated ;
     private   final  Object password;

    private RobotAuthentification(List<SimpleGrantedAuthority> authorities, Object password) {
        this.authorities = authorities;
        this.isAuthenticated = !authorities.isEmpty();
        this.password = password;
    }

    public  static RobotAuthentification token(String password){
           return  new RobotAuthentification(Collections.EMPTY_LIST, password);
    }

    public  static RobotAuthentification authenticated(){

        return  new RobotAuthentification(List.of(new SimpleGrantedAuthority("ROLE_robot")), null );
    }

    @Override
    public String getName() {
        return "Mr Robot  🤖";
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
     //  roleRobot = ;
        return authorities;
    }

    @Override
    public @Nullable Object getCredentials() {

        return password ;
    }

    @Override
    public @Nullable Object getDetails() {
        return null;
    }

    @Override
    public @Nullable Object getPrincipal() {
        return "Mr Robot  🤖";
    }

    @Override
    public boolean isAuthenticated() {
        return isAuthenticated;
    }

    @Override
    public void setAuthenticated(boolean isAuthenticated) throws IllegalArgumentException {
     throw new  RuntimeException("Please don't ");
    }

    @Override
    public Builder<?> toBuilder() {
        return Authentication.super.toBuilder();
    }
}
