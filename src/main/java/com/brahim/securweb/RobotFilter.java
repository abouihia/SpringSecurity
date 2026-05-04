package com.brahim.securweb;


import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.catalina.Authenticator;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

public class RobotFilter extends OncePerRequestFilter {


    private final String  HEAD_NAME = "x-robot-password";
    private final  AuthenticationManager authenticationManager;

    public RobotFilter(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {


       if( !Collections.list(request.getHeaderNames()).contains(HEAD_NAME)){
            filterChain.doFilter(request, response);
            return;
       }

        var password = request.getHeader(HEAD_NAME);
       var token = RobotAuthentification.token(password);
        Authentication  authenticate = authenticationManager.authenticate(token);

        if( authenticate != null){
           var context = SecurityContextHolder.createEmptyContext();
              context.setAuthentication(  authenticate);
              SecurityContextHolder.setContext(context);
           filterChain.doFilter(request, response);

        }else{
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.getWriter().println("You are not mister robot");
        }
    }
}
