package com.brahim.securweb;

import org.springframework.context.ApplicationListener;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationEventPublisher;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.oauth2.client.oidc.authentication.OidcAuthorizationCodeAuthenticationProvider;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import java.util.List;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,
                                                   AuthenticationEventPublisher eventPublisher) throws Exception {

        // Configuration globale du publisher d'événements (Success/Failure)
        http.getSharedObject(AuthenticationManagerBuilder.class)
                .authenticationEventPublisher(eventPublisher);

        return http
                // Ajout du provider personnalisé
                .authenticationProvider(new DanielAuthProvider())

                // Configuration des autorisations
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/private").authenticated()
                        .anyRequest().permitAll()
                )

                // Activation des différents modes d'authentification
                .formLogin(withDefaults())
                .httpBasic(withDefaults())
                .oauth2Login(withDefaults())

                // Utilisation fluide du Configurer personnalisé
                .with(new RobotConfigurer().password("toto").password("foo"), withDefaults())

                // Application du PostProcessor pour le Rate Limiting (ex: sur OpenID)
                .objectPostProcessor(new RateLimitePostProcessor(OidcAuthorizationCodeAuthenticationProvider.class))

                .build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        // Utilisation de l'API Builder (plus propre et moderne)
        return new InMemoryUserDetailsManager(
                User.withUsername("user")
                        .password("{noop}password")
                        .authorities(List.of()) // Préférable à Collections.EMPTY_LIST
                        .build()
        );
    }

    @Bean
    public ApplicationListener<AuthenticationSuccessEvent> onSuccess() {
        return event -> {
            String authClassName = event.getAuthentication().getClass().getSimpleName();
            String userName = event.getAuthentication().getName();
            System.out.println("Login 🌺 " + authClassName + " - " + userName);
        };
    }
}
