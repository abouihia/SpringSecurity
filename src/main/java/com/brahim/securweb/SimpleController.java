package com.brahim.securweb;


import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import java.util.Optional;

@RestController
public class SimpleController {

    @GetMapping("/")
    public String publicPage(){
        return "Hello world  test🌎";
    }

    @GetMapping("/private")
    public String privatePage(Authentication authentication){
        return "Well come Mr😧:::::" + getName(authentication) + ":::::: 👽";
    }

    //OAuth2AuthenticationToken
    private String getName(Authentication authentication){
         return  Optional.of(authentication).filter(OAuth2AuthenticationToken.class ::isInstance)
                 .map(OAuth2AuthenticationToken.class::cast)
                 .map(OAuth2AuthenticationToken::getPrincipal)
                 .map(DefaultOidcUser.class::cast)
                 .map(user -> user.getEmail())
                 .orElse(authentication.getName());
    }
}
